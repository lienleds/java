#!/bin/bash

# Java Fundamentals - Build All JARs
# This script builds JAR files for all fundamentals topics

echo "🚀 Java Fundamentals - Build All JAR Files"
echo "==========================================="
echo "📁 Current directory: $(pwd)"
echo ""

# List of available topics
topics=("syntax" "datatypes" "variables" "operators" "controlflow" "strings" "arrays" "methods")
successful_builds=()
failed_builds=()

# Function to build JAR for a topic
build_jar() {
    local topic=$1
    echo "🔧 Building JAR for $topic..."
    
    if [[ ! -d "$topic" ]]; then
        echo "❌ Directory $topic not found"
        failed_builds+=("$topic")
        return 1
    fi
    
    cd "$topic"
    
    # Build the JAR silently
    mvn clean package -q > /dev/null 2>&1
    
    if [ $? -eq 0 ]; then
        JAR_FILE=$(find target -name "*-executable.jar" 2>/dev/null | head -1)
        if [[ -f "$JAR_FILE" ]]; then
            JAR_SIZE=$(ls -lh "$JAR_FILE" | awk '{print $5}')
            echo "✅ $topic JAR built successfully ($JAR_SIZE)"
            successful_builds+=("$topic")
        else
            echo "❌ $topic JAR file not found after build"
            failed_builds+=("$topic")
        fi
    else
        echo "❌ $topic JAR build failed"
        failed_builds+=("$topic")
    fi
    
    cd ..
}

# Build JARs for all topics or specified topic
if [[ $# -eq 1 ]]; then
    # Single topic specified
    topic=$1
    if [[ " ${topics[*]} " =~ " $topic " ]]; then
        echo "🎯 Building JAR for single topic: $topic"
        echo ""
        build_jar "$topic"
    else
        echo "❌ Unknown topic: $topic"
        echo "Available topics: ${topics[*]}"
        exit 1
    fi
else
    # Build all topics
    echo "🎯 Building JARs for all topics..."
    echo ""
    
    for topic in "${topics[@]}"; do
        build_jar "$topic"
    done
fi

echo ""
echo "================================================="
echo "📊 JAR BUILD SUMMARY"
echo "================================================="
echo "✅ Successful builds (${#successful_builds[@]}): ${successful_builds[*]}"
if [ ${#failed_builds[@]} -gt 0 ]; then
    echo "❌ Failed builds (${#failed_builds[@]}): ${failed_builds[*]}"
fi

echo ""
echo "📦 JAR File Locations:"
for topic in "${successful_builds[@]}"; do
    jar_file=$(find "$topic/target" -name "*-executable.jar" 2>/dev/null | head -1)
    if [[ -f "$jar_file" ]]; then
        echo "   $topic: $jar_file"
    fi
done

echo ""
echo "🚀 Usage Examples:"
echo "   # Run a specific JAR:"
echo "   java -jar syntax/target/java-syntax-1.0.0-executable.jar"
echo ""
echo "   # Run JAR with script:"  
echo "   cd [topic] && ./run-jar.sh"
echo ""
echo "   # Test all JARs:"
echo "   for topic in ${topics[*]}; do cd \$topic && java -jar target/*-executable.jar && cd ..; done"

if [ ${#failed_builds[@]} -eq 0 ]; then
    echo ""
    echo "🎉 All JAR files built successfully!"
    echo "Ready for distribution and deployment!"
fi