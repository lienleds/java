#!/bin/bash

echo "🚀 Java Fundamentals - Run All Topics"
echo "====================================="

# Navigate to the fundamentals directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
FUNDAMENTALS_DIR="$SCRIPT_DIR"

echo "📁 Fundamentals directory: $FUNDAMENTALS_DIR"
echo ""

# List of available topics (now with JAR support!)
topics=("syntax" "datatypes" "variables" "operators" "controlflow" "strings" "arrays" "methods" "exceptions" "threads")
fileio_topics=("file-basics" "text-processing")
completed_topics=()
failed_topics=()

# Function to run a single topic
run_topic() {
    local topic=$1
    local topic_dir="$FUNDAMENTALS_DIR/$topic"
    
    echo "🔧 Running $topic demo..."
    echo "----------------------------------------"
    
    if [ -d "$topic_dir" ] && [ -f "$topic_dir/pom.xml" ]; then
        cd "$topic_dir"
        
        # Run the demo
        if mvn -q clean compile exec:java; then
            completed_topics+=("$topic")
            echo "✅ $topic demo completed successfully!"
        else
            failed_topics+=("$topic")
            echo "❌ $topic demo failed!"
        fi
        
        echo ""
    else
        echo "⚠️  Topic '$topic' not found or incomplete"
        failed_topics+=("$topic")
        echo ""
    fi
}

# Check if user wants to run specific topic
if [ $# -eq 1 ]; then
    topic=$1
    if [[ " ${topics[@]} " =~ " ${topic} " ]] || [[ " ${fileio_topics[@]} " =~ " ${topic} " ]]; then
        echo "🎯 Running single topic: $topic"
        echo ""
        run_topic "$topic"
    else
        echo "❌ Invalid topic: $topic"
        echo "Available topics: ${topics[*]}"
        exit 1
    fi
else
    # Run all topics
    echo "🎯 Running all available topics..."
    echo ""
    
    for i in "${!topics[@]}"; do
        topic="${topics[$i]}"
        run_topic "$topic"
        
        # Add separator between topics (except last one)
        if [ "$i" -ne "$((${#topics[@]} - 1))" ]; then
            echo "================================================="
            echo ""
        fi
    done
fi

# Summary
echo "================================================="
echo "📊 SUMMARY"
echo "================================================="
echo "✅ Completed topics (${#completed_topics[@]}): ${completed_topics[*]}"
if [ ${#failed_topics[@]} -gt 0 ]; then
    echo "❌ Failed topics (${#failed_topics[@]}): ${failed_topics[*]}"
fi
echo ""
# Run FileIO sub-topics
echo ""
echo "📁 FileIO Sub-topics:"
echo "===================="
for subtopic in "${fileio_topics[@]}"; do
    subtopic_dir="$FUNDAMENTALS_DIR/fileio/$subtopic"
    
    echo "📄 Running FileIO/$subtopic demo..."
    echo "----------------------------------------"
    
    if [ -d "$subtopic_dir" ] && [ -f "$subtopic_dir/pom.xml" ]; then
        cd "$subtopic_dir"
        
        if mvn -q clean compile exec:java; then
            completed_topics+=("fileio/$subtopic")
            echo "✅ FileIO/$subtopic demo completed successfully!"
        else
            failed_topics+=("fileio/$subtopic")
            echo "❌ FileIO/$subtopic demo failed!"
        fi
        
        echo ""
    else
        echo "⚠️  FileIO subtopic '$subtopic' not found or incomplete"
        failed_topics+=("fileio/$subtopic")
        echo ""
    fi
done

echo "🎓 Java Fundamentals Learning Complete!"
echo ""
echo "� Execution Summary:"
echo "   ✅ Completed topics: ${#completed_topics[@]}"
if [ ${#completed_topics[@]} -gt 0 ]; then
    printf "      • %s\n" "${completed_topics[@]}"
fi
echo "   ❌ Failed topics: ${#failed_topics[@]}"
if [ ${#failed_topics[@]} -gt 0 ]; then
    printf "      • %s\n" "${failed_topics[@]}"
fi
echo ""
echo "�💡 Next Steps:"
echo "   • Review the source code in each topic directory"
echo "   • Experiment by modifying the examples"
echo "   • Continue with 02-oop (Object-Oriented Programming)"
echo ""
echo "🔧 Individual Usage:"
echo "   ./run-all-fundamentals.sh [topic]"
echo "   Available topics: ${topics[*]}"
echo "   FileIO sub-topics: ${fileio_topics[*]}"
echo ""
echo "📦 JAR Files Available:"
echo "   Each topic now has an executable JAR file!"
echo "   • To create JAR: cd [topic] && ./run-jar.sh"
echo "   • To run JAR directly: java -jar [topic]/target/*-executable.jar"
echo "   • JARs are portable and can run on any system with Java"
echo ""
echo "🚀 JAR Benefits:"
echo "   • Self-contained executable files"
echo "   • Easy distribution and deployment"  
echo "   • Professional Java application packaging"
echo ""
echo "🧵 Threading & Concurrency:"
echo "   • Complete threading implementation with 14 comprehensive topics"
echo "   • Thread creation, synchronization, executor framework"
echo "   • Producer-consumer patterns, concurrent collections"
echo "   • Best practices and performance considerations"
echo ""
echo "⚠️  Exception Handling:"
echo "   • Comprehensive exception handling with SLF4J logging"
echo "   • Custom exceptions, chaining, and recovery patterns"
echo "   • Professional error management and reporting"
echo "   • Integration ready for OOP, Collections, and Advanced Features"
echo "   • Can run anywhere Java is installed"