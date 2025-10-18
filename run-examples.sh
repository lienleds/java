#!/bin/bash

# 🚀 Java Learning Repository - Example Runner
# This script runs all Java examples in the repository

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
PURPLE='\033[0;35m'
CYAN='\033[0;36m'
NC='\033[0m' # No Color

# Function to print colored output
print_color() {
    local color=$1
    local message=$2
    echo -e "${color}${message}${NC}"
}

# Function to print section header
print_header() {
    local title=$1
    echo
    print_color $CYAN "============================================"
    print_color $CYAN "  $title"
    print_color $CYAN "============================================"
    echo
}

# Function to print module header
print_module() {
    local module=$1
    echo
    print_color $YELLOW "🎯 Running Module: $module"
    print_color $YELLOW "-" | sed 's/./=/g' | head -c 40
    echo
}

# Function to run a Maven module
run_module() {
    local module_dir=$1
    local module_name=$2
    
    if [ ! -d "$module_dir" ]; then
        print_color $RED "❌ Module directory not found: $module_dir"
        return 1
    fi
    
    print_module "$module_name"
    
    cd "$module_dir"
    
    # Compile the module
    print_color $BLUE "📦 Compiling $module_name..."
    if mvn compile -q; then
        print_color $GREEN "✅ Compilation successful"
    else
        print_color $RED "❌ Compilation failed"
        cd - > /dev/null
        return 1
    fi
    
    # Run the module
    print_color $BLUE "🚀 Executing $module_name..."
    echo
    
    if mvn exec:java -q; then
        print_color $GREEN "✅ Execution completed successfully"
    else
        print_color $RED "❌ Execution failed"
    fi
    
    cd - > /dev/null
    return 0
}

# Function to show help
show_help() {
    print_header "Java Learning Repository - Help"
    
    echo "Usage: $0 [BUILD_TOOL] [MODULE]"
    echo
    echo "BUILD_TOOL:"
    echo "  maven, mvn    - Use Maven build tool (default)"
    echo "  gradle        - Use Gradle build tool"
    echo
    echo "MODULE (optional):"
    echo "  01-fundamentals     - Basic Java concepts"
    echo "  02-oop             - Object-Oriented Programming"
    echo "  03-collections     - Collections Framework"
    echo "  04-advanced        - Advanced Java Features"
    echo "  05-exceptions      - Exception Handling"
    echo "  06-file-io         - File I/O Operations"
    echo "  07-multithreading  - Concurrency and Threading"
    echo "  08-networking      - Network Programming"
    echo "  09-database        - Database Connectivity"
    echo "  10-frameworks      - Spring Framework"
    echo "  11-testing         - Unit Testing"
    echo "  12-design-patterns - Design Patterns"
    echo "  all               - Run all modules (default)"
    echo
    echo "Examples:"
    echo "  $0                           # Run all modules with Maven"
    echo "  $0 maven                     # Run all modules with Maven"
    echo "  $0 maven 01-fundamentals     # Run only fundamentals module"
    echo "  $0 gradle 02-oop            # Run only OOP module with Gradle"
    echo
    echo "Prerequisites:"
    echo "  - Java 11+ installed"
    echo "  - Maven 3.6+ installed"
    echo "  - Gradle 7+ installed (if using Gradle)"
    echo
}

# Function to check prerequisites
check_prerequisites() {
    print_color $BLUE "🔍 Checking prerequisites..."
    
    # Check Java
    if command -v java &> /dev/null; then
        java_version=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
        print_color $GREEN "✅ Java found: $java_version"
    else
        print_color $RED "❌ Java not found. Please install Java 11 or higher."
        return 1
    fi
    
    # Check build tool
    if [ "$1" = "gradle" ]; then
        if command -v gradle &> /dev/null; then
            gradle_version=$(gradle --version | grep "Gradle" | head -n 1)
            print_color $GREEN "✅ $gradle_version found"
        else
            print_color $RED "❌ Gradle not found. Please install Gradle 7 or higher."
            return 1
        fi
    else
        if command -v mvn &> /dev/null; then
            maven_version=$(mvn --version | grep "Apache Maven" | head -n 1)
            print_color $GREEN "✅ $maven_version found"
        else
            print_color $RED "❌ Maven not found. Please install Maven 3.6 or higher."
            return 1
        fi
    fi
    
    return 0
}

# Function to run all modules
run_all_modules() {
    local build_tool=$1
    
    print_header "Running All Java Learning Modules"
    
    # List of available modules
    modules=(
        "01-fundamentals:Java Fundamentals"
        "02-oop:Object-Oriented Programming"
        # Add more modules as they are created
    )
    
    local success_count=0
    local total_count=${#modules[@]}
    
    for module_info in "${modules[@]}"; do
        IFS=':' read -r module_dir module_name <<< "$module_info"
        
        if run_module "$module_dir" "$module_name"; then
            ((success_count++))
        fi
        
        # Add a small delay between modules for readability
        sleep 1
    done
    
    # Summary
    print_header "Execution Summary"
    print_color $BLUE "📊 Results:"
    print_color $GREEN "✅ Successful modules: $success_count"
    print_color $RED "❌ Failed modules: $((total_count - success_count))"
    print_color $BLUE "📈 Success rate: $(( success_count * 100 / total_count ))%"
    
    if [ $success_count -eq $total_count ]; then
        print_color $GREEN "🎉 All modules executed successfully!"
        return 0
    else
        print_color $YELLOW "⚠️ Some modules failed. Check the output above for details."
        return 1
    fi
}

# Function to run single module
run_single_module() {
    local build_tool=$1
    local module=$2
    
    case $module in
        "01-fundamentals")
            run_module "01-fundamentals" "Java Fundamentals"
            ;;
        "02-oop")
            run_module "02-oop" "Object-Oriented Programming"
            ;;
        "03-collections")
            run_module "03-collections" "Collections Framework"
            ;;
        "04-advanced")
            run_module "04-advanced-features" "Advanced Java Features"
            ;;
        "05-exceptions")
            run_module "05-exception-handling" "Exception Handling"
            ;;
        "06-file-io")
            run_module "06-file-io" "File I/O Operations"
            ;;
        "07-multithreading")
            run_module "07-multithreading" "Multithreading"
            ;;
        "08-networking")
            run_module "08-networking" "Network Programming"
            ;;
        "09-database")
            run_module "09-database" "Database Connectivity"
            ;;
        "10-frameworks")
            run_module "10-frameworks" "Spring Framework"
            ;;
        "11-testing")
            run_module "11-testing" "Unit Testing"
            ;;
        "12-design-patterns")
            run_module "12-design-patterns" "Design Patterns"
            ;;
        *)
            print_color $RED "❌ Unknown module: $module"
            print_color $YELLOW "💡 Use '$0 help' to see available modules"
            return 1
            ;;
    esac
}

# Main script logic
main() {
    # Parse command line arguments
    BUILD_TOOL="maven"
    MODULE="all"
    
    if [ $# -eq 0 ]; then
        # No arguments - run all with Maven
        BUILD_TOOL="maven"
        MODULE="all"
    elif [ $# -eq 1 ]; then
        if [ "$1" = "help" ] || [ "$1" = "--help" ] || [ "$1" = "-h" ]; then
            show_help
            return 0
        elif [ "$1" = "maven" ] || [ "$1" = "mvn" ] || [ "$1" = "gradle" ]; then
            BUILD_TOOL=$1
            MODULE="all"
        else
            BUILD_TOOL="maven"
            MODULE=$1
        fi
    elif [ $# -eq 2 ]; then
        BUILD_TOOL=$1
        MODULE=$2
    else
        print_color $RED "❌ Invalid arguments. Use '$0 help' for usage information."
        return 1
    fi
    
    # Normalize build tool name
    if [ "$BUILD_TOOL" = "mvn" ]; then
        BUILD_TOOL="maven"
    fi
    
    # Check prerequisites
    if ! check_prerequisites "$BUILD_TOOL"; then
        return 1
    fi
    
    # Change to script directory
    SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
    cd "$SCRIPT_DIR"
    
    print_header "Java Learning Repository Runner"
    print_color $BLUE "📂 Working directory: $SCRIPT_DIR"
    print_color $BLUE "🔧 Build tool: $BUILD_TOOL"
    print_color $BLUE "📚 Module: $MODULE"
    
    # Execute based on module selection
    if [ "$MODULE" = "all" ]; then
        run_all_modules "$BUILD_TOOL"
    else
        run_single_module "$BUILD_TOOL" "$MODULE"
    fi
    
    local exit_code=$?
    
    print_header "Execution Complete"
    
    if [ $exit_code -eq 0 ]; then
        print_color $GREEN "🎉 All tasks completed successfully!"
        print_color $BLUE "💡 Explore the source code to learn more about each concept."
        print_color $BLUE "📚 Check the README.md for detailed explanations."
    else
        print_color $YELLOW "⚠️ Some tasks encountered issues."
        print_color $BLUE "💡 Check the error messages above for troubleshooting."
    fi
    
    return $exit_code
}

# Run the main function with all arguments
main "$@"