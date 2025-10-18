# Windows Java Development Environment Setup Script
# This script automates the installation of Java development tools on Windows
# Run this script as Administrator in PowerShell

param(
    [switch]$SkipChocoInstall,
    [switch]$UseOpenJDK,
    [switch]$Quiet
)

# Set error handling
$ErrorActionPreference = "Stop"

# Colors for output (if supported)
$colors = @{
    Red = "Red"
    Green = "Green"  
    Yellow = "Yellow"
    Blue = "Blue"
    White = "White"
}

# Logging functions
function Write-Info {
    param([string]$Message)
    if (-not $Quiet) {
        Write-Host "[INFO] $Message" -ForegroundColor $colors.Blue
    }
}

function Write-Success {
    param([string]$Message)
    Write-Host "[SUCCESS] $Message" -ForegroundColor $colors.Green
}

function Write-Warning {
    param([string]$Message)
    Write-Host "[WARNING] $Message" -ForegroundColor $colors.Yellow
}

function Write-Error-Custom {
    param([string]$Message)
    Write-Host "[ERROR] $Message" -ForegroundColor $colors.Red
}

# Check if running as administrator
function Test-Administrator {
    $currentUser = [Security.Principal.WindowsIdentity]::GetCurrent()
    $principal = New-Object Security.Principal.WindowsPrincipal($currentUser)
    return $principal.IsInRole([Security.Principal.WindowsBuiltInRole]::Administrator)
}

# Check if command exists
function Test-Command {
    param([string]$CommandName)
    try {
        Get-Command $CommandName -ErrorAction Stop | Out-Null
        return $true
    }
    catch {
        return $false
    }
}

# Install Chocolatey package manager
function Install-Chocolatey {
    Write-Info "Checking for Chocolatey..."
    
    if (Test-Command "choco") {
        Write-Success "Chocolatey is already installed"
        choco --version
        return
    }
    
    if ($SkipChocoInstall) {
        Write-Warning "Skipping Chocolatey installation as requested"
        return
    }
    
    Write-Info "Installing Chocolatey package manager..."
    
    # Install Chocolatey
    Set-ExecutionPolicy Bypass -Scope Process -Force
    [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
    Invoke-Expression ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    
    # Refresh environment variables
    $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
    
    Write-Success "Chocolatey installed successfully"
}

# Install Java JDK
function Install-Java {
    Write-Info "Checking for Java..."
    
    # Check if Java is already installed with compatible version
    if (Test-Command "java") {
        $javaVersion = java -version 2>&1
        if ($javaVersion -match "17|18|19|20|21") {
            Write-Success "Compatible Java version already installed"
            java -version
            return
        }
    }
    
    Write-Info "Installing Oracle JDK..."
    
    if (-not (Test-Command "choco")) {
        Install-JavaManual
    } else {
        Install-JavaChocolatey
    }
}

# Install Java via Chocolatey
function Install-JavaChocolatey {
    Write-Info "Installing Oracle JDK via Chocolatey..."
    
    try {
        # Try Oracle JDK first
        choco install oracle17jdk -y
        Write-Success "Oracle JDK installed successfully via Chocolatey"
    }
    catch {
        Write-Warning "Oracle JDK Chocolatey installation failed, trying manual installation..."
        Install-JavaManual
    }
}

# Manual Java installation
function Install-JavaManual {
    Write-Info "Installing Oracle JDK manually..."
    
    $jdkUrl = "https://download.oracle.com/java/17/latest/jdk-17_windows-x64_bin.exe"
    $jdkInstaller = "$env:TEMP\oracle-jdk-17-installer.exe"
    
    try {
        Write-Info "Downloading JDK 17..."
        Invoke-WebRequest -Uri $jdkUrl -OutFile $jdkInstaller
        
        Write-Info "Running JDK installer..."
        Write-Warning "Please complete the JDK installation when the installer window appears"
        Start-Process -FilePath $jdkInstaller -ArgumentList "/s" -Wait
        
        Write-Success "Java installation completed"
        Remove-Item $jdkInstaller -ErrorAction SilentlyContinue
    }
    catch {
        Write-Error-Custom "Failed to install Java manually: $_"
        Write-Info "Please download and install Java manually from: https://www.oracle.com/java/technologies/downloads/"
        throw
    }
}

# Set up Java environment variables
function Set-JavaEnvironment {
    Write-Info "Setting up Java environment variables..."
    
    # Find Java installation
    $javaPath = $null
    $commonPaths = @(
        "${env:ProgramFiles}\Java\jdk-17*",
        "${env:ProgramFiles}\Java\jdk17*",
        "${env:ProgramFiles(x86)}\Java\jdk-17*",
        "${env:ProgramFiles}\Eclipse Adoptium\jdk-17*",
        "${env:ProgramFiles}\OpenJDK\jdk-17*"
    )
    
    foreach ($path in $commonPaths) {
        $resolved = Get-ChildItem $path -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($resolved -and (Test-Path "$($resolved.FullName)\bin\java.exe")) {
            $javaPath = $resolved.FullName
            break
        }
    }
    
    if (-not $javaPath) {
        Write-Error-Custom "Could not find Java installation"
        Write-Info "Please ensure Java is properly installed and try again"
        throw "Java installation not found"
    }
    
    Write-Info "Found Java at: $javaPath"
    
    # Set JAVA_HOME environment variable
    [System.Environment]::SetEnvironmentVariable("JAVA_HOME", $javaPath, "Machine")
    
    # Update PATH environment variable
    $currentPath = [System.Environment]::GetEnvironmentVariable("Path", "Machine")
    $javaBindir = "$javaPath\bin"
    
    if ($currentPath -notlike "*$javaBindir*") {
        $newPath = "$javaBindir;$currentPath"
        [System.Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")
    }
    
    # Update current session environment
    $env:JAVA_HOME = $javaPath
    $env:Path = "$javaBindir;$env:Path"
    
    Write-Success "JAVA_HOME configured: $javaPath"
}

# Install Maven
function Install-Maven {
    Write-Info "Checking for Maven..."
    
    if (Test-Command "mvn") {
        Write-Success "Maven is already installed"
        mvn --version
        return
    }
    
    Write-Info "Installing Maven..."
    
    if (Test-Command "choco") {
        try {
            choco install maven -y
            Write-Success "Maven installed successfully via Chocolatey"
        }
        catch {
            Write-Warning "Chocolatey installation failed, trying manual installation..."
            Install-MavenManual
        }
    } else {
        Install-MavenManual
    }
}

# Manual Maven installation
function Install-MavenManual {
    Write-Info "Installing Maven manually..."
    
    $mavenVersion = "3.9.4"
    $mavenUrl = "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
    $mavenZip = "$env:TEMP\apache-maven-$mavenVersion-bin.zip"
    $mavenInstallDir = "${env:ProgramFiles}\Apache\Maven"
    
    try {
        # Download Maven
        Write-Info "Downloading Maven..."
        Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip
        
        # Extract Maven
        Write-Info "Extracting Maven..."
        if (Test-Path $mavenInstallDir) {
            Remove-Item $mavenInstallDir -Recurse -Force
        }
        New-Item -ItemType Directory -Path $mavenInstallDir -Force | Out-Null
        
        Add-Type -AssemblyName System.IO.Compression.FileSystem
        [System.IO.Compression.ZipFile]::ExtractToDirectory($mavenZip, $env:TEMP)
        
        $extractedDir = "$env:TEMP\apache-maven-$mavenVersion"
        Copy-Item "$extractedDir\*" $mavenInstallDir -Recurse -Force
        
        # Set environment variables
        [System.Environment]::SetEnvironmentVariable("M2_HOME", $mavenInstallDir, "Machine")
        
        $currentPath = [System.Environment]::GetEnvironmentVariable("Path", "Machine")
        $mavenBinDir = "$mavenInstallDir\bin"
        
        if ($currentPath -notlike "*$mavenBinDir*") {
            $newPath = "$mavenBinDir;$currentPath"
            [System.Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")
        }
        
        # Update current session
        $env:M2_HOME = $mavenInstallDir
        $env:Path = "$mavenBinDir;$env:Path"
        
        # Clean up
        Remove-Item $mavenZip -ErrorAction SilentlyContinue
        Remove-Item $extractedDir -Recurse -ErrorAction SilentlyContinue
        
        Write-Success "Maven installed manually to $mavenInstallDir"
    }
    catch {
        Write-Error-Custom "Failed to install Maven manually: $_"
        throw
    }
}

# Install Git
function Install-Git {
    Write-Info "Checking for Git..."
    
    if (Test-Command "git") {
        Write-Success "Git is already installed"
        git --version
        return
    }
    
    Write-Info "Installing Git..."
    
    if (Test-Command "choco") {
        try {
            choco install git -y
            Write-Success "Git installed successfully via Chocolatey"
        }
        catch {
            Write-Warning "Chocolatey installation failed"
            Write-Info "Please install Git manually from: https://git-scm.com/download/win"
        }
    } else {
        Write-Info "Please install Git manually from: https://git-scm.com/download/win"
    }
}

# Install Node.js
function Install-NodeJS {
    Write-Info "Checking for Node.js..."
    
    if (Test-Command "node") {
        Write-Success "Node.js is already installed"
        node --version
        return
    }
    
    Write-Info "Installing Node.js..."
    
    if (Test-Command "choco") {
        try {
            choco install nodejs -y
            Write-Success "Node.js installed successfully via Chocolatey"
        }
        catch {
            Write-Warning "Chocolatey installation failed"
            Write-Info "Please install Node.js manually from: https://nodejs.org/"
        }
    } else {
        Write-Info "Please install Node.js manually from: https://nodejs.org/"
    }
}

# Install development tools
function Install-DevTools {
    Write-Info "Installing additional development tools..."
    
    if (Test-Command "choco") {
        $tools = @("wget", "curl", "7zip", "notepadplusplus", "vscode")
        
        foreach ($tool in $tools) {
            try {
                Write-Info "Installing $tool..."
                choco install $tool -y --limit-output
                Write-Success "$tool installed"
            }
            catch {
                Write-Warning "Failed to install $tool, continuing..."
            }
        }
    }
}

# Configure Git
function Set-GitConfiguration {
    Write-Info "Checking Git configuration..."
    
    if (-not (Test-Command "git")) {
        Write-Warning "Git not found, skipping configuration"
        return
    }
    
    $gitName = git config --global user.name 2>$null
    $gitEmail = git config --global user.email 2>$null
    
    if (-not $gitName -or -not $gitEmail) {
        Write-Warning "Git user information not configured"
        Write-Info "Please configure your Git user information:"
        
        $name = Read-Host "Enter your full name"
        $email = Read-Host "Enter your email address"
        
        git config --global user.name $name
        git config --global user.email $email
        git config --global init.defaultBranch main
        
        Write-Success "Git configured successfully"
    } else {
        Write-Success "Git is already configured"
        Write-Host "  Name: $gitName"
        Write-Host "  Email: $gitEmail"
    }
}

# Verify installation
function Test-Installation {
    Write-Info "Verifying installation..."
    
    $success = $true
    
    # Refresh environment variables
    $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
    
    # Check Java
    if ((Test-Command "java") -and (Test-Command "javac")) {
        Write-Success "✓ Java is installed and accessible"
        java -version 2>&1 | Select-Object -First 1
        javac -version
    } else {
        Write-Error-Custom "✗ Java installation verification failed"
        $success = $false
    }
    
    # Check Maven
    if (Test-Command "mvn") {
        Write-Success "✓ Maven is installed and accessible"
        mvn --version | Select-Object -First 1
    } else {
        Write-Error-Custom "✗ Maven installation verification failed"
        $success = $false
    }
    
    # Check Git
    if (Test-Command "git") {
        Write-Success "✓ Git is installed and accessible"
        git --version
    } else {
        Write-Error-Custom "✗ Git installation verification failed"
        $success = $false
    }
    
    # Check environment variables
    $javaHome = [System.Environment]::GetEnvironmentVariable("JAVA_HOME", "Machine")
    if ($javaHome -and (Test-Path "$javaHome\bin\java.exe")) {
        Write-Success "✓ JAVA_HOME is correctly configured: $javaHome"
    } else {
        Write-Error-Custom "✗ JAVA_HOME is not correctly configured"
        Write-Info "Current JAVA_HOME: $javaHome"
        $success = $false
    }
    
    return $success
}

# Test project compilation
function Test-ProjectCompilation {
    Write-Info "Testing Java project compilation..."
    
    # Navigate to project root (assuming script is in 00-setup-environment/scripts/)
    $scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
    $projectRoot = Split-Path -Parent (Split-Path -Parent $scriptDir)
    
    if (Test-Path "$projectRoot\pom.xml") {
        Push-Location $projectRoot
        try {
            Write-Info "Running Maven clean compile..."
            
            if (Test-Command "mvn") {
                $result = & mvn clean compile -q 2>&1
                if ($LASTEXITCODE -eq 0) {
                    Write-Success "✓ Project compilation successful"
                } else {
                    Write-Warning "✗ Project compilation failed - this may be normal if modules are incomplete"
                }
            } else {
                Write-Warning "Maven not available for testing"
            }
        }
        finally {
            Pop-Location
        }
    } else {
        Write-Warning "Could not find project pom.xml, skipping compilation test"
    }
}

# Main installation process
function Main {
    Write-Host "====================================" -ForegroundColor $colors.Blue
    Write-Host "  Windows Java Development Setup" -ForegroundColor $colors.Blue
    Write-Host "====================================" -ForegroundColor $colors.Blue
    Write-Host
    
    # Check administrator privileges
    if (-not (Test-Administrator)) {
        Write-Error-Custom "This script must be run as Administrator!"
        Write-Info "Please right-click PowerShell and select 'Run as Administrator'"
        exit 1
    }
    
    try {
        # Install components
        Install-Chocolatey
        Install-Java
        Set-JavaEnvironment
        Install-Maven
        Install-Git
        Install-NodeJS
        Install-DevTools
        
        # Configure tools
        Set-GitConfiguration
        
        # Refresh environment variables
        $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
        
        # Verify installation
        Write-Host
        Write-Host "====================================" -ForegroundColor $colors.Blue
        Write-Host "     Verification Phase" -ForegroundColor $colors.Blue
        Write-Host "====================================" -ForegroundColor $colors.Blue
        Write-Host
        
        if (Test-Installation) {
            Write-Host
            Write-Host "====================================" -ForegroundColor $colors.Green
            Write-Host "      Setup Complete!" -ForegroundColor $colors.Green
            Write-Host "====================================" -ForegroundColor $colors.Green
            Write-Host
            Write-Success "Your Windows Java development environment is ready!"
            Write-Host
            Write-Host "Next steps:"
            Write-Host "  1. Restart your PowerShell/Command Prompt"
            Write-Host "  2. Navigate to the Java learning repository"
            Write-Host "  3. Run: .\run-examples.sh to start learning"
            Write-Host "  4. Open your preferred IDE (IntelliJ IDEA, VS Code, etc.)"
            Write-Host
            Write-Host "Installed tools:"
            Write-Host "  • Java JDK (Oracle JDK 17+ preferred)"
            Write-Host "  • Maven build tool"
            Write-Host "  • Git version control"
            Write-Host "  • Node.js runtime"
            Write-Host "  • Chocolatey package manager"
            Write-Host "  • Development utilities"
            Write-Host
            
            # Test project compilation
            Test-ProjectCompilation
        } else {
            Write-Host
            Write-Host "====================================" -ForegroundColor $colors.Red
            Write-Host "    Setup Issues Detected" -ForegroundColor $colors.Red
            Write-Host "====================================" -ForegroundColor $colors.Red
            Write-Host
            Write-Error-Custom "There were issues during setup. Please review the errors above."
            Write-Info "You can:"
            Write-Info "  1. Fix the issues manually"
            Write-Info "  2. Re-run this script as Administrator"
            Write-Info "  3. Check the troubleshooting guide in setup\README.md"
            exit 1
        }
    }
    catch {
        Write-Error-Custom "Setup failed with error: $_"
        Write-Info "Please check the error message above and try again"
        exit 1
    }
}

# Handle script interruption
trap {
    Write-Error-Custom "Setup interrupted by user"
    exit 1
}

# Run main function
Main