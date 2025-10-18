#!/bin/bash

# Cross-Platform Java Development Environment Verification Script
# This script verifies that all required tools are properly installed and configured

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
PURPLE='\033[0;35m'
CYAN='\033[0;36m'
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

log_subheader() {
    echo -e "${CYAN}$1${NC}"
}

# Check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Get OS information
get_os_info() {
    if [[ "$OSTYPE" == "linux-gnu"* ]]; then
        OS="Linux"
        if [[ -f /etc/os-release ]]; then
            . /etc/os-release
            DISTRO="$NAME"
            VERSION="$VERSION"
        else
            DISTRO="Unknown Linux"
            VERSION="Unknown"
        fi
    elif [[ "$OSTYPE" == "darwin"* ]]; then
        OS="macOS"
        DISTRO="macOS"
        VERSION=$(sw_vers -productVersion)
    elif [[ "$OSTYPE" == "cygwin" ]] || [[ "$OSTYPE" == "msys" ]] || [[ "$OSTYPE" == "win32" ]]; then
        OS="Windows"
        DISTRO="Windows"
        VERSION=$(cmd.exe /c ver 2>/dev/null | grep -o '[0-9]*\.[0-9]*\.[0-9]*' | head -1)
    else
        OS="Unknown"
        DISTRO="Unknown"
        VERSION="Unknown"
    fi
}

# Check Java installation
check_java() {
    log_subheader "🔍 Checking Java Installation..."
    
    local java_ok=true
    
    # Check java command
    if command_exists java; then
        local java_version=$(java --version 2>&1 | head -1)
        echo "  ✓ Java runtime found: $java_version"
        
        # Check if version is 17 or higher (supports versions 17+)
        if echo "$java_version" | grep -qE "(1[7-9]|[2-9][0-9])"; then
            echo "  ✓ Java version is compatible (17+)"
        else
            echo "  ⚠️  Java version may be too old (requires 17+)"
            java_ok=false
        fi
    else
        echo "  ✗ Java runtime not found"
        java_ok=false
    fi
    
    # Check javac command
    if command_exists javac; then
        local javac_version=$(javac --version 2>&1)
        echo "  ✓ Java compiler found: $javac_version"
    else
        echo "  ✗ Java compiler (javac) not found"
        java_ok=false
    fi
    
    # Check JAVA_HOME
    if [[ -n "$JAVA_HOME" ]]; then
        echo "  ✓ JAVA_HOME is set: $JAVA_HOME"
        
        if [[ -f "$JAVA_HOME/bin/java" ]]; then
            echo "  ✓ JAVA_HOME points to valid Java installation"
        else
            echo "  ⚠️  JAVA_HOME does not contain valid Java installation"
            java_ok=false
        fi
    else
        echo "  ⚠️  JAVA_HOME environment variable not set"
        java_ok=false
    fi
    
    if [[ "$java_ok" == true ]]; then
        log_success "Java installation is correct"
        return 0
    else
        log_error "Java installation has issues"
        return 1
    fi
}

# Check Maven installation
check_maven() {
    log_subheader "🔨 Checking Maven Installation..."
    
    if command_exists mvn; then
        local maven_version=$(mvn --version 2>&1 | head -1)
        echo "  ✓ Maven found: $maven_version"
        
        # Check Maven home
        local maven_info=$(mvn --version 2>&1)
        local maven_home=$(echo "$maven_info" | grep "Maven home:" | cut -d: -f2- | xargs)
        if [[ -n "$maven_home" ]]; then
            echo "  ✓ Maven home: $maven_home"
        fi
        
        # Check Java version used by Maven
        local maven_java=$(echo "$maven_info" | grep "Java version:" | cut -d: -f2- | xargs)
        if [[ -n "$maven_java" ]]; then
            echo "  ✓ Maven using Java: $maven_java"
        fi
        
        log_success "Maven installation is correct"
        return 0
    else
        echo "  ⚠️  Maven not found (optional - Maven Wrapper can be used instead)"
        log_warning "Maven not installed (you can use ./mvnw instead)"
        return 1
    fi
}

# Check Git installation
check_git() {
    log_subheader "📚 Checking Git Installation..."
    
    if command_exists git; then
        local git_version=$(git --version 2>&1)
        echo "  ✓ Git found: $git_version"
        
        # Check Git configuration
        local git_name=$(git config --global user.name 2>/dev/null || echo "")
        local git_email=$(git config --global user.email 2>/dev/null || echo "")
        
        if [[ -n "$git_name" && -n "$git_email" ]]; then
            echo "  ✓ Git user configured: $git_name <$git_email>"
        else
            echo "  ⚠️  Git user not configured (run: git config --global user.name/user.email)"
        fi
        
        log_success "Git installation is correct"
        return 0
    else
        echo "  ✗ Git not found"
        log_error "Git installation missing"
        return 1
    fi
}

# Check Node.js installation (optional)
check_nodejs() {
    log_subheader "🟢 Checking Node.js Installation (Optional)..."
    
    if command_exists node; then
        local node_version=$(node --version 2>&1)
        echo "  ✓ Node.js found: $node_version"
        
        if command_exists npm; then
            local npm_version=$(npm --version 2>&1)
            echo "  ✓ npm found: v$npm_version"
        fi
        
        log_success "Node.js installation is correct"
        return 0
    else
        echo "  ⚠️  Node.js not found (optional for some development tools)"
        log_warning "Node.js not installed (optional)"
        return 1
    fi
}

# Check IDE installations
check_ides() {
    log_subheader "💻 Checking IDE Availability..."
    
    local ides_found=false
    
    # Check for IntelliJ IDEA
    if command_exists idea; then
        echo "  ✓ IntelliJ IDEA command line launcher found"
        ides_found=true
    elif [[ "$OS" == "macOS" ]] && [[ -d "/Applications/IntelliJ IDEA Community Edition.app" ]]; then
        echo "  ✓ IntelliJ IDEA Community Edition found (macOS)"
        ides_found=true
    elif [[ "$OS" == "macOS" ]] && [[ -d "/Applications/IntelliJ IDEA.app" ]]; then
        echo "  ✓ IntelliJ IDEA Ultimate found (macOS)"
        ides_found=true
    fi
    
    # Check for VS Code
    if command_exists code; then
        echo "  ✓ Visual Studio Code command line found"
        ides_found=true
    elif [[ "$OS" == "macOS" ]] && [[ -d "/Applications/Visual Studio Code.app" ]]; then
        echo "  ✓ Visual Studio Code found (macOS)"
        ides_found=true
    fi
    
    # Check for Eclipse
    if command_exists eclipse; then
        echo "  ✓ Eclipse command line launcher found"
        ides_found=true
    fi
    
    if [[ "$ides_found" == true ]]; then
        log_success "At least one IDE is available"
        return 0
    else
        echo "  ⚠️  No common IDEs detected via command line"
        log_warning "Consider installing IntelliJ IDEA, VS Code, or Eclipse"
        return 1
    fi
}

# Test Maven Wrapper
check_maven_wrapper() {
    log_subheader "🔧 Checking Maven Wrapper..."
    
    # Navigate to project root (assuming script is in 00-setup-environment/scripts/)
    PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
    
    if [[ -f "$PROJECT_ROOT/mvnw" ]]; then
        echo "  ✓ Maven Wrapper script found (Unix)"
        
        if [[ -x "$PROJECT_ROOT/mvnw" ]]; then
            echo "  ✓ Maven Wrapper is executable"
        else
            echo "  ⚠️  Maven Wrapper is not executable (run: chmod +x mvnw)"
        fi
    else
        echo "  ⚠️  Maven Wrapper script not found"
    fi
    
    if [[ -f "$PROJECT_ROOT/mvnw.cmd" ]]; then
        echo "  ✓ Maven Wrapper script found (Windows)"
    else
        echo "  ⚠️  Maven Wrapper batch file not found"
    fi
    
    if [[ -f "$PROJECT_ROOT/.mvn/wrapper/maven-wrapper.properties" ]]; then
        echo "  ✓ Maven Wrapper properties found"
        local wrapper_version=$(grep "distributionUrl" "$PROJECT_ROOT/.mvn/wrapper/maven-wrapper.properties" | cut -d= -f2 | grep -o '[0-9]\+\.[0-9]\+\.[0-9]\+')
        if [[ -n "$wrapper_version" ]]; then
            echo "  ✓ Maven Wrapper version: $wrapper_version"
        fi
    else
        echo "  ⚠️  Maven Wrapper properties not found"
    fi
}

# Test project structure
check_project_structure() {
    log_subheader "📁 Checking Project Structure..."
    
    PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
    
    # Check main pom.xml
    if [[ -f "$PROJECT_ROOT/pom.xml" ]]; then
        echo "  ✓ Main pom.xml found"
    else
        echo "  ✗ Main pom.xml not found"
        return 1
    fi
    
    # Check README
    if [[ -f "$PROJECT_ROOT/README.md" ]]; then
        echo "  ✓ Main README.md found"
    else
        echo "  ⚠️  Main README.md not found"
    fi
    
    # Check for modules
    local module_count=0
    for module_dir in "$PROJECT_ROOT"/*/; do
        if [[ -f "$module_dir/pom.xml" ]]; then
            module_name=$(basename "$module_dir")
            echo "  ✓ Module found: $module_name"
            ((module_count++))
        fi
    done
    
    echo "  ✓ Found $module_count Java learning modules"
    
    # Check run script
    if [[ -f "$PROJECT_ROOT/run-examples.sh" ]]; then
        echo "  ✓ Run examples script found"
        
        if [[ -x "$PROJECT_ROOT/run-examples.sh" ]]; then
            echo "  ✓ Run examples script is executable"
        else
            echo "  ⚠️  Run examples script is not executable (run: chmod +x run-examples.sh)"
        fi
    else
        echo "  ⚠️  Run examples script not found"
    fi
}

# Test compilation
test_compilation() {
    log_subheader "🔨 Testing Project Compilation..."
    
    PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
    
    if [[ ! -f "$PROJECT_ROOT/pom.xml" ]]; then
        echo "  ✗ Cannot test compilation - no pom.xml found"
        return 1
    fi
    
    cd "$PROJECT_ROOT"
    
    # Try Maven first
    if command_exists mvn; then
        echo "  🔨 Testing with Maven..."
        if mvn clean compile -q >/dev/null 2>&1; then
            echo "  ✓ Maven compilation successful"
            return 0
        else
            echo "  ⚠️  Maven compilation failed"
        fi
    fi
    
    # Try Maven Wrapper
    if [[ -f "mvnw" ]]; then
        echo "  🔨 Testing with Maven Wrapper..."
        if ./mvnw clean compile -q >/dev/null 2>&1; then
            echo "  ✓ Maven Wrapper compilation successful"
            return 0
        else
            echo "  ⚠️  Maven Wrapper compilation failed"
        fi
    fi
    
    echo "  ⚠️  Could not test compilation (this may be normal for incomplete projects)"
    return 1
}

# Performance and system info
check_system_resources() {
    log_subheader "💾 Checking System Resources..."
    
    # Memory
    if [[ "$OS" == "Linux" ]]; then
        local total_mem=$(free -m | awk 'NR==2{printf "%.1f", $2/1024}')
        local available_mem=$(free -m | awk 'NR==2{printf "%.1f", ($2-$3)/1024}')
        echo "  💾 Memory: ${available_mem}GB available of ${total_mem}GB total"
    elif [[ "$OS" == "macOS" ]]; then
        local total_mem=$(sysctl -n hw.memsize | awk '{printf "%.1f", $1/1024/1024/1024}')
        echo "  💾 Memory: ${total_mem}GB total"
    fi
    
    # Disk space
    local disk_space=$(df -h . | awk 'NR==2{print $4}')
    echo "  💿 Available disk space: $disk_space"
    
    # CPU cores
    if [[ "$OS" == "Linux" ]]; then
        local cpu_cores=$(nproc)
        echo "  🖥️  CPU cores: $cpu_cores"
    elif [[ "$OS" == "macOS" ]]; then
        local cpu_cores=$(sysctl -n hw.ncpu)
        echo "  🖥️  CPU cores: $cpu_cores"
    fi
    
    # Java memory settings recommendation
    echo "  📝 Recommended IDE memory settings:"
    echo "     • IntelliJ IDEA: -Xms2g -Xmx4g (minimum)"
    echo "     • Eclipse: -Xms2g -Xmx4g (minimum)"
}

# Generate report
generate_report() {
    local issues=0
    
    echo
    log_header "📋 VERIFICATION SUMMARY"
    echo "════════════════════════"
    
    echo "System Information:"
    echo "  • OS: $OS"
    echo "  • Distribution: $DISTRO"
    echo "  • Version: $VERSION"
    echo "  • Shell: $SHELL"
    echo
    
    echo "Required Tools:"
    if check_java >/dev/null 2>&1; then
        echo "  ✅ Java JDK - Installed and configured"
    else
        echo "  ❌ Java JDK - Issues detected"
        ((issues++))
    fi
    
    if check_git >/dev/null 2>&1; then
        echo "  ✅ Git - Installed and configured"
    else
        echo "  ❌ Git - Not properly installed"
        ((issues++))
    fi
    
    echo
    echo "Optional Tools:"
    if check_maven >/dev/null 2>&1; then
        echo "  ✅ Maven - Installed"
    else
        echo "  ⚠️  Maven - Not installed (Maven Wrapper available)"
    fi
    
    if check_nodejs >/dev/null 2>&1; then
        echo "  ✅ Node.js - Installed"
    else
        echo "  ⚠️  Node.js - Not installed (optional)"
    fi
    
    if check_ides >/dev/null 2>&1; then
        echo "  ✅ IDE - At least one detected"
    else
        echo "  ⚠️  IDE - None detected via command line"
    fi
    
    echo
    echo "Project Status:"
    PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
    echo "  📁 Project location: $PROJECT_ROOT"
    
    if test_compilation >/dev/null 2>&1; then
        echo "  ✅ Compilation - Working"
    else
        echo "  ⚠️  Compilation - Could not verify (may be normal)"
    fi
    
    echo
    if [[ $issues -eq 0 ]]; then
        log_success "🎉 Your Java development environment is ready!"
        echo
        echo "Next steps:"
        echo "  1. Navigate to: $PROJECT_ROOT"
        echo "  2. Run: ./run-examples.sh"
        echo "  3. Open your favorite IDE"
        echo "  4. Start with module 01-fundamentals"
        echo
        return 0
    else
        log_error "⚠️  Found $issues critical issues that need attention"
        echo
        echo "Please fix the issues above and run this script again."
        echo "For help, see: 00-setup-environment/README.md"
        echo
        return 1
    fi
}

# Main verification process
main() {
    # Clear screen for better presentation
    clear
    
    echo "🔍 Java Development Environment Verification"
    echo "=============================================="
    echo
    
    # Get system information
    get_os_info
    log_info "Detected system: $OS ($DISTRO $VERSION)"
    echo
    
    # Run all checks with detailed output
    check_java
    echo
    
    check_maven
    echo
    
    check_git
    echo
    
    check_nodejs
    echo
    
    check_ides
    echo
    
    check_maven_wrapper
    echo
    
    check_project_structure
    echo
    
    test_compilation
    echo
    
    check_system_resources
    echo
    
    # Generate final report
    generate_report
}

# Handle script interruption
trap 'echo; log_error "Verification interrupted"; exit 1' INT

# Run main function
main "$@"