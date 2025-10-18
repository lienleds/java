#!/bin/bash

# =====================================================
# 🗂️ Java FileIO Binary Operations Demo Runner
# =====================================================

set -e  # Exit on any error

echo "🚀 Starting FileIO Binary Operations Demo..."
echo "=============================================="

# Check if Maven is available
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed or not in PATH"
    echo "Please install Maven to run this demo"
    exit 1
fi

echo "🔨 Building Maven project..."
if mvn clean compile -q; then
    echo "✅ Build successful!"
else
    echo "❌ Build failed!"
    exit 1
fi

echo ""
echo "🎯 Executing Binary Operations Demo:"
echo "----------------------------------------"

# Run the main class
mvn exec:java -Dexec.mainClass="fileio.binary.BinaryOperationsDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Binary Operations demo completed successfully!"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi

echo ""
echo "📚 Learn More:"
echo "   • Review the source code: src/main/java/fileio/binary/BinaryOperationsDemo.java"
echo "   • Experiment with different binary formats and data types"
echo "   • Try implementing your own serialization mechanisms"
echo "   • Explore memory-mapped files for large datasets"
echo ""
echo "🎓 Key Concepts Covered:"
echo "   • Basic binary I/O with FileInputStream/FileOutputStream"
echo "   • Data streams for primitive types"
echo "   • Object serialization and deserialization"
echo "   • Random access files and record structures"
echo "   • Memory-mapped files and FileChannels"
echo "   • Binary file formats and endianness handling"
echo "   • Performance optimization techniques"
echo ""
echo "⚡ Performance Tips:"
echo "   • Use buffered streams for small, frequent I/O operations"
echo "   • Use FileChannels for large sequential transfers"
echo "   • Use memory-mapped files for random access to large files"
echo "   • Always handle endianness for cross-platform compatibility"