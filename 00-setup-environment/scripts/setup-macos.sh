#!/bin/bash

# macOS Java Development Environment Setup Script
# This script automates the installation of Java development tools on macOS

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

# Check if running on macOS
check_macos() {
    if [[ "$OSTYPE" != "darwin"* ]]; then
        log_error "This script is designed for macOS only!"
        exit 1
    fi
    log_info "Detected macOS system"
}

# Check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Install Homebrew if not present
install_homebrew() {
    log_info "Checking for Homebrew..."
    
    if command_exists brew; then
        log_success "Homebrew is already installed"
        brew update
    else
        log_info "Installing Homebrew..."
        /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
        
        # Add Homebrew to PATH for Apple Silicon Macs
        if [[ $(uname -m) == "arm64" ]]; then
            echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
            eval "$(/opt/homebrew/bin/brew shellenv)"
        fi
        
        log_success "Homebrew installed successfully"
    fi
}

# Install Java JDK
install_java() {
    log_info "Checking for Java..."
    
    if command_exists java && java --version 2>&1 | grep -q "17\|18\|19\|20\|21"; then
        log_success "Compatible Java version already installed"
        java --version
    else
        log_info "Installing Oracle JDK 17..."
        
        # Try Oracle JDK via Homebrew first
        if brew install --cask oracle-jdk 2>/dev/null; then
            log_success "Oracle JDK installed via Homebrew"
        else
            log_info "Homebrew Oracle JDK not available, trying manual installation..."
            install_oracle_jdk_manual
        fi
        
        log_success "Oracle JDK 17 installed successfully"
    fi
}

# Manual Oracle JDK installation for macOS
install_oracle_jdk_manual() {
    log_info "Installing Oracle JDK manually..."
    
    local jdk_url="https://download.oracle.com/java/17/latest/jdk-17_macos-x64_bin.dmg"
    local jdk_arm_url="https://download.oracle.com/java/17/latest/jdk-17_macos-aarch64_bin.dmg"
    local temp_dmg="/tmp/oracle-jdk-17.dmg"
    
    # Detect architecture
    if [[ $(uname -m) == "arm64" ]]; then
        log_info "Detected Apple Silicon (ARM64)"
        jdk_url="$jdk_arm_url"
    else
        log_info "Detected Intel (x64)"
    fi
    
    log_info "Downloading Oracle JDK 17..."
    log_warning "You may need to accept Oracle's license agreement manually"
    
    # Download JDK
    if curl -L -o "$temp_dmg" "$jdk_url"; then
        log_info "Oracle JDK downloaded successfully"
        log_info "Please manually install the downloaded DMG file:"
        log_info "1. Open $temp_dmg"
        log_info "2. Follow the installation wizard"
        log_info "3. Press any key here when installation is complete..."
        
        # Open the DMG file
        open "$temp_dmg"
        
        # Wait for user confirmation
        read -n 1 -s
        
        # Clean up
        rm -f "$temp_dmg"
    else
        log_error "Failed to download Oracle JDK"
        log_info "Please manually download and install Oracle JDK from:"
        log_info "https://www.oracle.com/java/technologies/downloads/"
        log_warning "Press any key to continue after manual installation..."
        read -n 1 -s
    fi
}

# Set up Java environment variables
setup_java_env() {
    log_info "Setting up Java environment variables..."
    
    # Determine shell configuration file
    if [[ $SHELL == *"zsh"* ]]; then
        SHELL_CONFIG="$HOME/.zshrc"
    else
        SHELL_CONFIG="$HOME/.bash_profile"
    fi
    
    # Check if JAVA_HOME is already set correctly
    if [[ -n "$JAVA_HOME" ]] && [[ -f "$JAVA_HOME/bin/java" ]]; then
        log_success "JAVA_HOME is already configured correctly: $JAVA_HOME"
    else
        log_info "Configuring JAVA_HOME..."
        
        # Use java_home utility to find Java installation
        JAVA_PATH=$(/usr/libexec/java_home -v 17 2>/dev/null || /usr/libexec/java_home 2>/dev/null)
        
        if [[ -n "$JAVA_PATH" ]]; then
            # Add JAVA_HOME to shell configuration
            echo "" >> "$SHELL_CONFIG"
            echo "# Java Environment Variables" >> "$SHELL_CONFIG"
            echo "export JAVA_HOME=\"$JAVA_PATH\"" >> "$SHELL_CONFIG"
            echo "export PATH=\"\$JAVA_HOME/bin:\$PATH\"" >> "$SHELL_CONFIG"
            
            # Export for current session
            export JAVA_HOME="$JAVA_PATH"
            export PATH="$JAVA_HOME/bin:$PATH"
            
            log_success "JAVA_HOME configured: $JAVA_HOME"
        else
            log_error "Could not determine Java installation path"
            exit 1
        fi
    fi
}

# Install Maven
install_maven() {
    log_info "Checking for Maven..."
    
    if command_exists mvn; then
        log_success "Maven is already installed"
        mvn --version
    else
        log_info "Installing Maven..."
        brew install maven
        log_success "Maven installed successfully"
    fi
}

# Install Git
install_git() {
    log_info "Checking for Git..."
    
    if command_exists git; then
        log_success "Git is already installed"
        git --version
    else
        log_info "Installing Git..."
        brew install git
        log_success "Git installed successfully"
    fi
}

# Install Node.js (useful for some Java tools and documentation)
install_nodejs() {
    log_info "Checking for Node.js..."
    
    if command_exists node; then
        log_success "Node.js is already installed"
        node --version
    else
        log_info "Installing Node.js..."
        brew install node
        log_success "Node.js installed successfully"
    fi
}

# Configure Git if not already configured
configure_git() {
    log_info "Checking Git configuration..."
    
    if [[ -z "$(git config --global user.name)" ]] || [[ -z "$(git config --global user.email)" ]]; then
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

# Install development tools
install_dev_tools() {
    log_info "Installing additional development tools..."
    
    # Install command line tools if not present
    if ! xcode-select -p >/dev/null 2>&1; then
        log_info "Installing Xcode Command Line Tools..."
        xcode-select --install
        log_warning "Please complete the Xcode Command Line Tools installation when prompted"
        log_warning "Press any key to continue after installation is complete..."
        read -n 1
    fi
    
    # Install useful development utilities
    log_info "Installing development utilities..."
    
    # Tools that are commonly useful for Java development
    local tools=(
        "wget"          # Download utility
        "curl"          # Already installed on macOS, but ensuring latest
        "tree"          # Directory structure visualization
        "jq"            # JSON processor
        "htop"          # Process monitoring
    )
    
    for tool in "${tools[@]}"; do
        if command_exists "$tool"; then
            log_success "$tool is already installed"
        else
            log_info "Installing $tool..."
            brew install "$tool" || log_warning "Failed to install $tool, continuing..."
        fi
    done
}

# Verify installation
verify_installation() {
    log_info "Verifying installation..."
    
    local success=true
    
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
    echo "  macOS Java Development Setup"
    echo "=================================="
    echo
    
    # Check system compatibility
    check_macos
    
    # Install components
    install_homebrew
    install_java
    setup_java_env
    install_maven
    install_git
    install_nodejs
    install_dev_tools
    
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
        log_success "Your macOS Java development environment is ready!"
        echo
        echo "Next steps:"
        echo "  1. Restart your terminal or run: source ~/.zshrc (or ~/.bash_profile)"
        echo "  2. Navigate to the Java learning repository"
        echo "  3. Run: ./run-examples.sh to start learning"
        echo "  4. Open your preferred IDE (IntelliJ IDEA, VS Code, etc.)"
        echo
        echo "Installed tools:"
        echo "  • Java JDK (Oracle JDK 17+ preferred)"
        echo "  • Maven build tool"
        echo "  • Git version control"
        echo "  • Node.js runtime"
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
        log_info "  2. Re-run this script: ./setup-macos.sh"
        log_info "  3. Check the troubleshooting guide in 00-setup-environment/README.md"
        exit 1
    fi
}

# Handle script interruption
trap 'log_error "Setup interrupted by user"; exit 1' INT

# Run main function
main "$@"