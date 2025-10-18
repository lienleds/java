# 🛠️ Java Development Environment Setup Guide

Welcome to the comprehensive Java development environment setup guide! This guide will help you set up everything needed to run the Java Learning Repository on your system.

## 📋 Table of Contents

- [🎯 Overview](#-overview)
- [💻 System Requirements](#-system-requirements)
- [☕ Java Development Kit (JDK)](#-java-development-kit-jdk)
- [🔨 Build Tools](#-build-tools)
- [🎨 IDE Setup](#-ide-setup)
- [🚀 Quick Setup Scripts](#-quick-setup-scripts)
- [✅ Verification](#-verification)
- [🐛 Troubleshooting](#-troubleshooting)
- [🔧 Advanced Configuration](#-advanced-configuration)

## 🎯 Overview

To work with this Java Learning Repository, you'll need:

1. **Java Development Kit (JDK) 17+** - The core Java runtime and development tools
2. **Maven 3.6+** - Build automation and dependency management (optional but recommended)
3. **Git** - Version control system
4. **IDE/Editor** - IntelliJ IDEA, Eclipse, or VS Code (recommended)

## 💻 System Requirements

### Minimum Requirements
- **OS**: Windows 10+, macOS 10.14+, or Linux (Ubuntu 18.04+, CentOS 7+)
- **RAM**: 4GB (8GB+ recommended for IDE)
- **Storage**: 2GB free space
- **Internet**: Required for downloading dependencies

### Recommended Requirements
- **OS**: Latest stable version of your preferred OS
- **RAM**: 8GB+ (16GB for optimal IDE performance)
- **Storage**: 5GB+ free space
- **CPU**: Multi-core processor for parallel builds

## ☕ Java Development Kit (JDK)

### Option 1: Oracle JDK (Recommended for learning)

#### Windows
1. **Download**: Visit [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/)
2. **Install**: Download JDK 17 or later `.exe` installer
3. **Run**: Execute the installer and follow the setup wizard
4. **Verify**: Open Command Prompt and run:
   ```cmd
   java --version
   javac --version
   ```

#### macOS
1. **Download**: Visit [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/)
2. **Install**: Download JDK 17 or later `.dmg` installer
3. **Run**: Open the `.dmg` file and follow installation instructions
4. **Verify**: Open Terminal and run:
   ```bash
   java --version
   javac --version
   ```

#### Linux (Ubuntu/Debian)
```bash
# Update package list
sudo apt update

# Install Oracle JDK (if available in repository)
sudo apt install oracle-java17-installer oracle-java17-set-default

# Or download manually from Oracle website
wget https://download.oracle.com/java/17/latest/jdk-17_linux-x64_bin.tar.gz
sudo tar -xzf jdk-17_linux-x64_bin.tar.gz -C /opt/
sudo update-alternatives --install /usr/bin/java java /opt/jdk-17/bin/java 1
sudo update-alternatives --install /usr/bin/javac javac /opt/jdk-17/bin/javac 1
```

### Option 2: OpenJDK (Free alternative - fallback option)

#### Using SDKMAN (Alternative for Linux/macOS)
```bash
# Install SDKMAN
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"

# Install Oracle JDK (preferred) or OpenJDK
sdk install java 17.0.8-oracle  # Oracle JDK
# or
sdk install java 17.0.8-tem     # Eclipse Temurin OpenJDK
sdk use java 17.0.8-oracle
sdk default java 17.0.8-oracle
```

#### Using Package Managers

**macOS (Homebrew)**:
```bash
# Install Homebrew if not already installed
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Try Oracle JDK first, fallback to OpenJDK
brew install --cask oracle-jdk || brew install openjdk@17

# If using OpenJDK, add to PATH
echo 'export PATH="/usr/local/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

**Linux (Ubuntu/Debian)**:
```bash
sudo apt update

# Try Oracle JDK first (may require additional repository setup)
sudo apt install oracle-java17-installer oracle-java17-set-default || \
sudo apt install openjdk-17-jdk openjdk-17-jre

# Set JAVA_HOME (adjust path based on installation)
echo 'export JAVA_HOME=/usr/lib/jvm/java-17-oracle' >> ~/.bashrc || \
echo 'export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64' >> ~/.bashrc
echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.bashrc
source ~/.bashrc
```

**Windows (Chocolatey)**:
```powershell
# Install Chocolatey (if not already installed)
Set-ExecutionPolicy Bypass -Scope Process -Force
iex ((New-Object System.Net.WebClient).DownloadString('https://chocolatey.org/install.ps1'))

# Install Oracle JDK (preferred) or OpenJDK fallback
choco install oracle17jdk || choco install openjdk17
```

### Setting JAVA_HOME

#### Windows
1. **System Properties** → **Advanced** → **Environment Variables**
2. **New System Variable**:
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (adjust path as needed)
3. **Update PATH**: Add `%JAVA_HOME%\bin` to your PATH variable

#### macOS/Linux
Add to your shell profile (`~/.bashrc`, `~/.zshrc`, etc.):
```bash
export JAVA_HOME=/path/to/your/jdk
export PATH=$JAVA_HOME/bin:$PATH
```

## 🔨 Build Tools

### Maven Installation

#### Option 1: Download from Apache
1. **Download**: Visit [Maven Download Page](https://maven.apache.org/download.cgi)
2. **Extract**: Unzip to a directory (e.g., `C:\Program Files\Maven` or `/opt/maven`)
3. **Set Environment**:
   - **Windows**: Add `M2_HOME` and update PATH
   - **macOS/Linux**: Add to shell profile:
     ```bash
     export M2_HOME=/path/to/maven
     export PATH=$M2_HOME/bin:$PATH
     ```

#### Option 2: Package Managers

**macOS (Homebrew)**:
```bash
brew install maven
```

**Linux (Ubuntu/Debian)**:
```bash
sudo apt update
sudo apt install maven
```

**Windows (Chocolatey)**:
```powershell
choco install maven
```

#### Option 3: Use Maven Wrapper (Recommended)
This repository includes Maven Wrapper, so you can use `./mvnw` (Linux/macOS) or `mvnw.cmd` (Windows) without installing Maven separately.

### Gradle (Alternative)

#### Installation via Package Managers
**macOS (Homebrew)**:
```bash
brew install gradle
```

**Linux (Ubuntu/Debian)**:
```bash
sudo apt update
sudo apt install gradle
```

**Windows (Chocolatey)**:
```powershell
choco install gradle
```

## 🎨 IDE Setup

### IntelliJ IDEA (Recommended)

#### Community Edition (Free)
1. **Download**: [IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/)
2. **Install**: Follow platform-specific installation instructions
3. **Configuration**:
   - **Open Project**: File → Open → Select the `java` directory
   - **SDK Setup**: File → Project Structure → Project → Project SDK → Select your JDK
   - **Maven Integration**: Should auto-detect `pom.xml` files

#### Useful Plugins
- **SonarLint**: Code quality analysis
- **Checkstyle**: Code style checking
- **GitToolBox**: Enhanced Git integration
- **Rainbow Brackets**: Visual bracket matching

### Visual Studio Code

#### Installation
1. **Download**: [VS Code](https://code.visualstudio.com/)
2. **Install**: Follow platform-specific instructions

#### Essential Extensions
Install these extensions for Java development:
```json
{
  "recommendations": [
    "vscjava.vscode-java-pack",
    "redhat.java",
    "vscjava.vscode-maven",
    "vscjava.vscode-java-debug",
    "vscjava.vscode-java-test",
    "sonarsource.sonarlint-vscode"
  ]
}
```

#### Configuration
Create `.vscode/settings.json` in the project root:
```json
{
  "java.home": "/path/to/your/jdk",
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-17",
      "path": "/path/to/your/jdk"
    }
  ],
  "maven.executable.path": "/path/to/maven/bin/mvn"
}
```

### Eclipse IDE

#### Installation
1. **Download**: [Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/)
2. **Install**: Extract and run
3. **Configuration**:
   - **Import Project**: File → Import → Existing Maven Projects
   - **JDK Setup**: Window → Preferences → Java → Installed JREs

## 🚀 Quick Setup Scripts

We provide automated setup scripts for different platforms:

### macOS Setup Script
```bash
# Run the macOS setup script
./scripts/setup-macos.sh
```

### Linux Setup Script
```bash
# Run the Linux setup script
./scripts/setup-linux.sh
```

### Windows Setup Script
```powershell
# Run the Windows setup script (PowerShell as Administrator)
.\scripts\setup-windows.ps1
```

### Manual Verification Script
```bash
# Verify your installation
./scripts/verify-setup.sh
```

## ✅ Verification

After installation, verify your setup:

### 1. Java Installation
```bash
java --version
javac --version
echo $JAVA_HOME  # Linux/macOS
echo %JAVA_HOME% # Windows
```

Expected output (version may vary):
```
java 17.0.8 2023-07-18 LTS
Java(TM) SE Runtime Environment (build 17.0.8+9-LTS-211)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.8+9-LTS-211, mixed mode, sharing)

javac 17.0.8
```

### 2. Maven Installation
```bash
mvn --version
```

Expected output:
```
Apache Maven 3.9.4 (dfbb324ad4a7c8fb0bf182e6d91b0ae20e3d2dd9)
Maven home: /opt/maven
Java version: 17.0.8, vendor: Eclipse Adoptium
```

### 3. Build Project
```bash
# Navigate to project root
cd /path/to/java-learning-repository

# Clean and compile
mvn clean compile

# Run a specific module
mvn exec:java -pl 01-fundamentals
```

### 4. IDE Integration Test
- **Open the project** in your chosen IDE
- **Navigate** to `01-fundamentals/src/main/java/com/javalearning/fundamentals/FundamentalsDemo.java`
- **Run the main method** - should execute without errors
- **Check** that syntax highlighting and auto-completion work

## 🐛 Troubleshooting

### Common Issues

#### 1. "java: command not found"
**Problem**: Java is not in your PATH or not installed properly.

**Solutions**:
- **Verify installation**: Check if Java is installed in expected location
- **Update PATH**: Ensure `JAVA_HOME/bin` is in your system PATH
- **Restart terminal**: Changes to environment variables may require restart

#### 2. "JAVA_HOME is not defined correctly"
**Problem**: JAVA_HOME environment variable is not set or points to wrong location.

**Solutions**:
```bash
# Find Java installation
which java  # Linux/macOS
where java  # Windows

# Set JAVA_HOME (adjust path as needed)
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk  # Linux
export JAVA_HOME=/usr/libexec/java_home         # macOS
set JAVA_HOME=C:\Program Files\Java\jdk-17     # Windows
```

#### 3. "mvn: command not found"
**Problem**: Maven is not installed or not in PATH.

**Solutions**:
- **Use Maven Wrapper**: Use `./mvnw` instead of `mvn`
- **Install Maven**: Follow Maven installation instructions above
- **Check PATH**: Ensure Maven's `bin` directory is in PATH

#### 4. IDE Cannot Find JDK
**Problem**: IDE is not configured to use the correct JDK.

**Solutions**:
- **IntelliJ**: File → Project Structure → Project → Project SDK
- **Eclipse**: Window → Preferences → Java → Installed JREs
- **VS Code**: Update `.vscode/settings.json` with correct Java path

#### 5. Permission Denied (Linux/macOS)
**Problem**: Scripts are not executable.

**Solution**:
```bash
chmod +x 00-setup-environment/scripts/*.sh
chmod +x run-examples.sh
```

#### 6. Module Not Found Errors
**Problem**: Project structure is not recognized.

**Solutions**:
- **Refresh project**: In IDE, refresh/reload the project
- **Re-import**: Delete `.idea` folder (IntelliJ) and re-open project
- **Clean build**: Run `mvn clean compile`

### Platform-Specific Issues

#### macOS
- **Gatekeeper warnings**: Right-click script → Open → Allow
- **Command Line Tools**: Install with `xcode-select --install`
- **Permission issues**: Use `sudo` for system-wide installations

#### Windows
- **PowerShell execution policy**: Run `Set-ExecutionPolicy RemoteSigned`
- **Path separators**: Use backslashes in Windows paths
- **Long path names**: Enable long path support in Windows 10+

#### Linux
- **Package manager variations**: Commands may differ between distributions
- **Java alternatives**: Use `update-alternatives` to manage multiple Java versions
- **Firewall**: Ensure development ports are not blocked

## 🔧 Advanced Configuration

### Multiple Java Versions

#### Using SDKMAN (Linux/macOS)
```bash
# List available Java versions
sdk list java

# Install multiple versions
sdk install java 11.0.20-tem
sdk install java 17.0.8-tem
sdk install java 21.0.1-tem

# Switch between versions
sdk use java 17.0.8-tem        # Current session
sdk default java 17.0.8-tem    # Set as default
```

#### Using jenv (macOS)
```bash
# Install jenv
brew install jenv

# Add to shell profile
echo 'export PATH="$HOME/.jenv/bin:$PATH"' >> ~/.zshrc
echo 'eval "$(jenv init -)"' >> ~/.zshrc

# Add Java versions
jenv add /Library/Java/JavaVirtualMachines/jdk-11.jdk/Contents/Home
jenv add /Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home

# Set global version
jenv global 17
```

### IDE Performance Tuning

#### IntelliJ IDEA
Create/edit `idea.vmoptions`:
```
-Xms2g
-Xmx8g
-XX:ReservedCodeCacheSize=1g
-XX:+UseConcMarkSweepGC
-XX:SoftRefLRUPolicyMSPerMB=50
-ea
```

#### Eclipse
Edit `eclipse.ini`:
```
-vmargs
-Xms2g
-Xmx8g
-XX:PermSize=256m
-XX:MaxPermSize=512m
```

### Maven Configuration

#### Settings.xml Configuration
Create `~/.m2/settings.xml`:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 
          http://maven.apache.org/xsd/settings-1.0.0.xsd">
    
    <localRepository>${user.home}/.m2/repository</localRepository>
    
    <profiles>
        <profile>
            <id>default</id>
            <properties>
                <maven.compiler.source>17</maven.compiler.source>
                <maven.compiler.target>17</maven.compiler.target>
            </properties>
        </profile>
    </profiles>
    
    <activeProfiles>
        <activeProfile>default</activeProfile>
    </activeProfiles>
</settings>
```

### Git Configuration

#### Basic Setup
```bash
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
git config --global init.defaultBranch main
```

#### Useful Aliases
```bash
git config --global alias.st status
git config --global alias.co checkout
git config --global alias.br branch
git config --global alias.ci commit
git config --global alias.unstage 'reset HEAD --'
```

## 🎯 Next Steps

After completing the environment setup:

1. **✅ Verify Installation**: Run all verification commands
2. **🚀 Test Build**: Execute `mvn clean compile` successfully  
3. **📚 Start Learning**: Begin with Module 1 (Fundamentals)
4. **🎨 Customize IDE**: Install recommended plugins and themes
5. **📖 Read Documentation**: Explore individual module README files

## 📚 Additional Resources

### Documentation
- [Oracle Java Documentation](https://docs.oracle.com/en/java/)
- [Maven User Centre](https://maven.apache.org/users/index.html)
- [IntelliJ IDEA Documentation](https://www.jetbrains.com/help/idea/)

### Learning Resources
- [Java Tutorial (Oracle)](https://docs.oracle.com/javase/tutorial/)
- [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [Git Handbook](https://guides.github.com/introduction/git-handbook/)

### Community Support
- [Stack Overflow - Java](https://stackoverflow.com/questions/tagged/java)
- [Reddit - r/learnjava](https://www.reddit.com/r/learnjava/)
- [Java Code Geeks](https://www.javacodegeeks.com/)

---

**🎉 Welcome to Java Development!** 

Your development environment is now ready for an amazing learning journey. If you encounter any issues not covered in this guide, please check the troubleshooting section or refer to the community resources listed above.

**Happy Coding!** ☕✨