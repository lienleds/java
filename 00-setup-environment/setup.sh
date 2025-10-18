#!/bin/bash

# Java Development Environment Setup Launcher
# This script detects your operating system and runs the appropriate setup script

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
PURPLE='\033[0;35m'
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

log_header() {
    echo -e "${PURPLE}$1${NC}"
}

# Get script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Detect operating system
detect_os() {
    if [[ "$OSTYPE" == "linux-gnu"* ]]; then
        OS="linux"
        OS_NAME="Linux"
    elif [[ "$OSTYPE" == "darwin"* ]]; then
        OS="macos"
        OS_NAME="macOS"
    elif [[ "$OSTYPE" == "cygwin" ]] || [[ "$OSTYPE" == "msys" ]] || [[ "$OSTYPE" == "win32" ]]; then
        OS="windows"
        OS_NAME="Windows"
    else
        OS="unknown"
        OS_NAME="Unknown"
    fi
}

# Show welcome message
show_welcome() {
    clear
    echo
    log_header "🚀 Java Development Environment Setup"
    echo "========================================"
    echo
    echo "Welcome to the automated Java development environment setup!"
    echo "This will install and configure everything you need to start learning Java."
    echo
    echo "What will be installed:"
    echo "  • Java Development Kit (JDK 17+)"
    echo "  • Maven build tool"
    echo "  • Git version control"
    echo "  • Development utilities"
    echo "  • IDE recommendations"
    echo
}

# Show OS-specific information
show_os_info() {
    log_info "Detected operating system: $OS_NAME"
    echo
    
    case $OS in
        "linux")
            echo "📋 Setup will:"
            echo "  • Update system packages"
            echo "  • Install Oracle JDK 17 via package manager or manual download"
            echo "  • Configure environment variables"
            echo "  • Install Maven and Git"
            echo "  • Set up SDKMAN for Java version management"
            ;;
        "macos")
            echo "📋 Setup will:"
            echo "  • Install Homebrew (if not present)"
            echo "  • Install Oracle JDK 17 via Homebrew or direct download"
            echo "  • Configure environment variables"
            echo "  • Install Maven and Git"
            echo "  • Install development utilities"
            ;;
        "windows")
            echo "📋 Setup will:"
            echo "  • Install Chocolatey package manager"
            echo "  • Install Oracle JDK via Chocolatey or direct download"
            echo "  • Configure environment variables"
            echo "  • Install Maven and Git"
            echo "  • Install development utilities"
            log_warning "Windows setup requires Administrator privileges!"
            ;;
        *)
            log_error "Unsupported operating system: $OS_NAME"
            echo "Please manually install Java 17+, Maven, and Git"
            exit 1
            ;;
    esac
}

# Get user confirmation
get_confirmation() {
    echo
    read -p "Do you want to proceed with the installation? (y/N): " -n 1 -r
    echo
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        log_info "Setup cancelled by user"
        exit 0
    fi
}

# Run platform-specific setup
run_setup() {
    echo
    log_info "Starting $OS_NAME setup..."
    echo
    
    case $OS in
        "linux")
            bash "$SCRIPT_DIR/scripts/setup-linux.sh"
            ;;
        "macos")
            bash "$SCRIPT_DIR/scripts/setup-macos.sh"
            ;;
        "windows")
            log_info "Please run the Windows PowerShell script as Administrator:"
            log_info "PowerShell -ExecutionPolicy Bypass -File \"$SCRIPT_DIR/scripts/setup-windows.ps1\""
            echo
            log_warning "This bash launcher cannot run PowerShell scripts directly"
            log_warning "Please open PowerShell as Administrator and run the command above"
            ;;
    esac
}

# Show verification instructions
show_verification() {
    echo
    log_header "🔍 Next Steps"
    echo "=============="
    echo
    log_info "After setup completes, verify your installation:"
    echo
    echo "1. Run the verification script:"
    echo "   bash $SCRIPT_DIR/scripts/verify-setup.sh"
    echo
    echo "2. Test the Java learning repository:"
    echo "   cd $(dirname "$SCRIPT_DIR")"
    echo "   ./run-examples.sh"
    echo
    echo "3. Open your IDE and import the project"
    echo
    log_success "Happy coding! ☕✨"
}

# Main function
main() {
    detect_os
    show_welcome
    show_os_info
    get_confirmation
    run_setup
    show_verification
}

# Handle interruption
trap 'echo; log_error "Setup interrupted"; exit 1' INT

# Run main function
main "$@"