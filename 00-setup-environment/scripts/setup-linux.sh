#!/bin/bash

# Linux Java Development Environment Setup Script
# This script automates the installation of Java development tools on Linux

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Logging functions
log_info() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

log_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

log_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Detect Linux distribution
detect_distro() {
    if [[ -f /etc/os-release ]]; then
        . /etc/os-release
        DISTRO=$ID
        VERSION=$VERSION_ID
    elif [[ -f /etc/redhat-release ]]; then
        DISTRO="centos"
    elif [[ -f /etc/debian_version ]]; then
        DISTRO="debian"
    else
        DISTRO="unknown"
    fi
    
    log_info "Detected Linux distribution: $DISTRO"
}

# Check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Update package manager
update_system() {
    log_info "Updating system packages..."
    
    case $DISTRO in
        ubuntu|debian)
            sudo apt update && sudo apt upgrade -y
            ;;
        fedora)
            sudo dnf update -y
            ;;
        centos|rhel)
            sudo yum update -y
            ;;
        arch|manjaro)
            sudo pacman -Syu --noconfirm
            ;;
        opensuse*)
            sudo zypper refresh && sudo zypper update -y
            ;;
        *)
            log_warning "Unknown distribution, skipping system update"
            ;;
    esac
    
    log_success "System packages updated"
}

# Install basic build tools
install_build_essentials() {
    log_info "Installing build essentials..."
    
    case $DISTRO in
        ubuntu|debian)
            sudo apt install -y build-essential curl wget unzip zip git tree
            ;;
        fedora)
            sudo dnf groupinstall -y "Development Tools"
            sudo dnf install -y curl wget unzip zip git tree
            ;;
        centos|rhel)
            sudo yum groupinstall -y "Development Tools"
            sudo yum install -y curl wget unzip zip git tree
            ;;
        arch|manjaro)
            sudo pacman -S --noconfirm base-devel curl wget unzip zip git tree
            ;;
        opensuse*)
            sudo zypper install -y -t pattern devel_basis
            sudo zypper install -y curl wget unzip zip git tree
            ;;
    esac
    
    log_success "Build essentials installed"
}

# Install Java JDK
install_java() {
    log_info "Checking for Java..."
    
    if command_exists java && java --version 2>&1 | grep -q "17\|18\|19\|20\|21"; then
        log_success "Compatible Java version already installed"
        java --version
        return
    fi
    
    log_info "Installing Oracle JDK 17..."
    
    # Try to install Oracle JDK, fallback to OpenJDK if needed
    if ! install_oracle_jdk_linux; then
        log_warning "Oracle JDK installation failed or not available, installing OpenJDK as fallback..."
        install_openjdk_linux
    fi
}

# Install Oracle JDK on Linux
install_oracle_jdk_linux() {
    log_info "Attempting Oracle JDK installation..."
    
    case $DISTRO in
        ubuntu|debian)
            # Try Oracle JDK via repository (may not always be available)
            if sudo apt update && sudo apt install -y oracle-java17-installer oracle-java17-set-default 2>/dev/null; then
                log_success "Oracle JDK installed via repository"
                return 0
            else
                log_info "Oracle JDK repository not available, trying manual installation..."
                return 1
            fi
            ;;
        *)
            # For other distributions, use manual installation
            return 1
            ;;
    esac
}

# Install OpenJDK as fallback
install_openjdk_linux() {
    log_info "Installing OpenJDK 17 as fallback..."
    
    case $DISTRO in
        ubuntu|debian)
            sudo apt install -y openjdk-17-jdk openjdk-17-jre
            ;;
        fedora)
            sudo dnf install -y java-17-openjdk java-17-openjdk-devel
            ;;
        centos|rhel)
            # For CentOS 7, we might need to enable additional repositories
            if [[ $VERSION == "7" ]]; then
                sudo yum install -y epel-release
            fi
            sudo yum install -y java-17-openjdk java-17-openjdk-devel
            ;;
        arch|manjaro)
            sudo pacman -S --noconfirm jdk17-openjdk
            ;;
        opensuse*)
            sudo zypper install -y java-17-openjdk java-17-openjdk-devel
            ;;
        *)
            log_error "Unsupported distribution for automatic Java installation"
            log_info "Please install Java 17+ manually and re-run this script"
            exit 1
            ;;
    esac
    
    log_success "OpenJDK 17 installed successfully (Oracle JDK fallback)"
}

# Set up Java environment variables
setup_java_env() {
    log_info "Setting up Java environment variables..."
    
    # Find Java installation path
    JAVA_PATH=""
    
    # Common Java installation paths
    local java_paths=(
        "/usr/lib/jvm/java-17-openjdk"
        "/usr/lib/jvm/java-17-openjdk-amd64"
        "/usr/lib/jvm/java-17-openjdk-arm64"
        "/usr/lib/jvm/jdk-17"
        "/opt/java/openjdk"
        "/usr/lib/jvm/default-java"
    )
    
    for path in "${java_paths[@]}"; do
        if [[ -d "$path" && -f "$path/bin/java" ]]; then
            JAVA_PATH="$path"
            break
        fi
    done
    
    # If not found in common paths, try to find it dynamically
    if [[ -z "$JAVA_PATH" ]]; then
        JAVA_PATH=$(find /usr/lib/jvm -name "java-17-openjdk*" -type d 2>/dev/null | head -1)
    fi
    
    if [[ -z "$JAVA_PATH" ]]; then
        log_error "Could not find Java installation path"
        exit 1
    fi
    
    # Check if JAVA_HOME is already set correctly
    if [[ "$JAVA_HOME" == "$JAVA_PATH" ]]; then
        log_success "JAVA_HOME is already configured correctly: $JAVA_HOME"
        return
    fi
    
    log_info "Configuring JAVA_HOME to: $JAVA_PATH"
    
    # Add JAVA_HOME to various shell configuration files
    local shell_configs=(
        "$HOME/.bashrc"
        "$HOME/.bash_profile"
        "$HOME/.zshrc"
        "$HOME/.profile"
    )
    
    for config in "${shell_configs[@]}"; do
        if [[ -f "$config" ]]; then
            # Remove any existing JAVA_HOME entries
            sed -i '/^export JAVA_HOME=/d' "$config" 2>/dev/null || true
            sed -i '/^export PATH=.*JAVA_HOME/d' "$config" 2>/dev/null || true
            
            # Add new JAVA_HOME configuration
            echo "" >> "$config"
            echo "# Java Environment Variables (added by setup script)" >> "$config"
            echo "export JAVA_HOME=\"$JAVA_PATH\"" >> "$config"
            echo "export PATH=\"\$JAVA_HOME/bin:\$PATH\"" >> "$config"
        fi
    done
    
    # Export for current session
    export JAVA_HOME="$JAVA_PATH"
    export PATH="$JAVA_HOME/bin:$PATH"
    
    log_success "JAVA_HOME configured: $JAVA_HOME"
}

# Install Maven
install_maven() {
    log_info "Checking for Maven..."
    
    if command_exists mvn; then
        log_success "Maven is already installed"
        mvn --version | head -1
        return
    fi
    
    log_info "Installing Maven..."
    
    case $DISTRO in
        ubuntu|debian)
            sudo apt install -y maven
            ;;
        fedora)
            sudo dnf install -y maven
            ;;
        centos|rhel)
            sudo yum install -y maven
            ;;
        arch|manjaro)
            sudo pacman -S --noconfirm maven
            ;;
        opensuse*)
            sudo zypper install -y maven
            ;;
        *)
            # Manual installation for unsupported distributions
            install_maven_manual
            return
            ;;
    esac
    
    log_success "Maven installed successfully"
}

# Manual Maven installation
install_maven_manual() {
    log_info "Installing Maven manually..."
    
    local maven_version="3.9.4"
    local maven_url="https://archive.apache.org/dist/maven/maven-3/${maven_version}/binaries/apache-maven-${maven_version}-bin.tar.gz"
    local install_dir="/opt/maven"
    
    # Download and install Maven
    cd /tmp
    wget "$maven_url" -O "apache-maven-${maven_version}-bin.tar.gz"
    sudo mkdir -p "$install_dir"
    sudo tar -xzf "apache-maven-${maven_version}-bin.tar.gz" -C "$install_dir" --strip-components=1
    
    # Set up Maven environment variables
    local shell_configs=(
        "$HOME/.bashrc"
        "$HOME/.bash_profile"
        "$HOME/.zshrc"
        "$HOME/.profile"
    )
    
    for config in "${shell_configs[@]}"; do
        if [[ -f "$config" ]]; then
            echo "export M2_HOME=\"$install_dir\"" >> "$config"
            echo "export PATH=\"\$M2_HOME/bin:\$PATH\"" >> "$config"
        fi
    done
    
    # Export for current session
    export M2_HOME="$install_dir"
    export PATH="$M2_HOME/bin:$PATH"
    
    log_success "Maven installed manually to $install_dir"
}

# Install Node.js
install_nodejs() {
    log_info "Checking for Node.js..."
    
    if command_exists node; then
        log_success "Node.js is already installed"
        node --version
        return
    fi
    
    log_info "Installing Node.js..."
    
    case $DISTRO in
        ubuntu|debian)
            curl -fsSL https://deb.nodesource.com/setup_lts.x | sudo -E bash -
            sudo apt install -y nodejs
            ;;
        fedora)
            sudo dnf install -y nodejs npm
            ;;
        centos|rhel)
            sudo yum install -y nodejs npm
            ;;
        arch|manjaro)
            sudo pacman -S --noconfirm nodejs npm
            ;;
        opensuse*)
            sudo zypper install -y nodejs16 npm16
            ;;
        *)
            log_warning "Skipping Node.js installation for unsupported distribution"
            return
            ;;
    esac
    
    log_success "Node.js installed successfully"
}

# Configure Git if not already configured
configure_git() {
    log_info "Checking Git configuration..."
    
    if [[ -z "$(git config --global user.name 2>/dev/null)" ]] || [[ -z "$(git config --global user.email 2>/dev/null)" ]]; then
        log_warning "Git user information not configured"
        log_info "Please configure your Git user information:"
        
        read -p "Enter your full name: " git_name
        read -p "Enter your email address: " git_email
        
        git config --global user.name "$git_name"
        git config --global user.email "$git_email"
        git config --global init.defaultBranch main
        
        log_success "Git configured successfully"
    else
        log_success "Git is already configured"
        echo "  Name: $(git config --global user.name)"
        echo "  Email: $(git config --global user.email)"
    fi
}

# Install SDKMAN (for managing multiple Java versions)
install_sdkman() {
    log_info "Installing SDKMAN for Java version management..."
    
    if [[ -d "$HOME/.sdkman" ]]; then
        log_success "SDKMAN is already installed"
        return
    fi
    
    curl -s "https://get.sdkman.io" | bash
    source "$HOME/.sdkman/bin/sdkman-init.sh" 2>/dev/null || true
    
    log_success "SDKMAN installed successfully"
    log_info "You can use SDKMAN to install and manage multiple Java versions:"
    log_info "  sdk list java          # List available Java versions"
    log_info "  sdk install java 17    # Install Java 17"
    log_info "  sdk use java 17        # Use Java 17 for current session"
}

# Verify installation
verify_installation() {
    log_info "Verifying installation..."
    
    local success=true
    
    # Reload environment variables
    source ~/.bashrc 2>/dev/null || source ~/.profile 2>/dev/null || true
    
    # Check Java
    if command_exists java && command_exists javac; then
        log_success "✓ Java is installed and accessible"
        java --version | head -1
        javac --version
    else
        log_error "✗ Java installation verification failed"
        success=false
    fi
    
    # Check Maven
    if command_exists mvn; then
        log_success "✓ Maven is installed and accessible"
        mvn --version | head -1
    else
        log_error "✗ Maven installation verification failed"
        success=false
    fi
    
    # Check Git
    if command_exists git; then
        log_success "✓ Git is installed and accessible"
        git --version
    else
        log_error "✗ Git installation verification failed"
        success=false
    fi
    
    # Check environment variables
    if [[ -n "$JAVA_HOME" ]] && [[ -f "$JAVA_HOME/bin/java" ]]; then
        log_success "✓ JAVA_HOME is correctly configured: $JAVA_HOME"
    else
        log_error "✗ JAVA_HOME is not correctly configured"
        log_info "Current JAVA_HOME: ${JAVA_HOME:-'not set'}"
        success=false
    fi
    
    if [[ "$success" == true ]]; then
        log_success "All verifications passed!"
        return 0
    else
        log_error "Some verifications failed. Please check the errors above."
        return 1
    fi
}

# Test Java project compilation
test_project() {
    log_info "Testing Java project compilation..."
    
    # Navigate to project root (assuming script is in 00-setup-environment/scripts/)
    PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
    
    if [[ -f "$PROJECT_ROOT/pom.xml" ]]; then
        cd "$PROJECT_ROOT"
        log_info "Running Maven clean compile..."
        
        if mvn clean compile -q; then
            log_success "✓ Project compilation successful"
        else
            log_warning "✗ Project compilation failed - this may be normal if modules are incomplete"
        fi
    else
        log_warning "Could not find project pom.xml, skipping compilation test"
    fi
}

# Main installation process
main() {
    echo "=================================="
    echo "  Linux Java Development Setup"
    echo "=================================="
    echo
    
    # Detect system
    detect_distro
    
    # Install components
    update_system
    install_build_essentials
    install_java
    setup_java_env
    install_maven
    install_nodejs
    install_sdkman
    
    # Configure tools
    configure_git
    
    # Verify everything works
    echo
    echo "=================================="
    echo "     Verification Phase"
    echo "=================================="
    echo
    
    if verify_installation; then
        echo
        echo "=================================="
        echo "      Setup Complete!"
        echo "=================================="
        echo
        log_success "Your Linux Java development environment is ready!"
        echo
        echo "Next steps:"
        echo "  1. Restart your terminal or run: source ~/.bashrc"
        echo "  2. Navigate to the Java learning repository"
        echo "  3. Run: ./run-examples.sh to start learning"
        echo "  4. Open your preferred IDE (IntelliJ IDEA, VS Code, etc.)"
        echo
        echo "Installed tools:"
        echo "  • Java JDK (Oracle JDK 17+ preferred)"
        echo "  • Maven build tool"
        echo "  • Git version control"
        echo "  • Node.js runtime"
        echo "  • SDKMAN (Java version manager)"
        echo "  • Development utilities"
        echo
        
        # Test project if available
        test_project
        
    else
        echo
        echo "=================================="
        echo "    Setup Issues Detected"
        echo "=================================="
        echo
        log_error "There were issues during setup. Please review the errors above."
        log_info "You can:"
        log_info "  1. Fix the issues manually"
        log_info "  2. Re-run this script: ./setup-linux.sh"
        log_info "  3. Check the troubleshooting guide in 00-setup-environment/README.md"
        exit 1
    fi
}

# Handle script interruption
trap 'log_error "Setup interrupted by user"; exit 1' INT

# Check if running as root (not recommended)
if [[ $EUID -eq 0 ]]; then
    log_warning "Running as root is not recommended!"
    log_warning "This script will use sudo when necessary."
    read -p "Do you want to continue? (y/N): " -n 1 -r
    echo
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        exit 1
    fi
fi

# Run main function
main "$@"