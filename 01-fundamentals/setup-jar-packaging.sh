#!/bin/bash

# Master script to add JAR packaging to all Java fundamentals topics

echo "🚀 Adding JAR Packaging to All Java Fundamentals Topics"
echo "======================================================="
echo ""

TOPICS=("variables" "operators" "controlflow" "strings" "arrays" "methods")

for TOPIC in "${TOPICS[@]}"; do
    echo "🔧 Processing topic: $TOPIC"
    
    # Check if topic directory exists
    if [[ ! -d "$TOPIC" ]]; then
        echo "❌ Directory $TOPIC not found, skipping..."
        continue
    fi
    
    cd "$TOPIC"
    
    # Check if pom.xml exists
    if [[ ! -f "pom.xml" ]]; then
        echo "❌ pom.xml not found in $TOPIC, skipping..."
        cd ..
        continue
    fi
    
    # Get the main class name (capitalize first letter and add Demo)
    MAIN_CLASS_NAME=$(echo "$TOPIC" | sed 's/.*/\L&/; s/[a-z]/\U&/')Demo
    
    # Add JAR packaging if not already present
    if ! grep -q "maven-shade-plugin" pom.xml; then
        echo "  📦 Adding JAR packaging configuration..."
        
        # Find the closing </plugin> tag for exec plugin and add shade plugin after it
        sed -i '' '/<\/plugin>/,/<\/plugins>/{
            /<\/plugins>/{
                i\
\
            <!-- Shade Plugin for executable JAR with all dependencies -->\
            <plugin>\
                <groupId>org.apache.maven.plugins</groupId>\
                <artifactId>maven-shade-plugin</artifactId>\
                <version>3.5.1</version>\
                <executions>\
                    <execution>\
                        <phase>package</phase>\
                        <goals>\
                            <goal>shade</goal>\
                        </goals>\
                        <configuration>\
                            <transformers>\
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">\
                                    <mainClass>'"$TOPIC"'.'"$MAIN_CLASS_NAME"'</mainClass>\
                                </transformer>\
                            </transformers>\
                            <finalName>${project.artifactId}-${project.version}-executable</finalName>\
                        </configuration>\
                    </execution>\
                </executions>\
            </plugin>
            }
        }' pom.xml
        
        echo "  ✅ JAR packaging added to $TOPIC"
    else
        echo "  ⚠️ JAR packaging already exists in $TOPIC"
    fi
    
    # Create JAR run script if it doesn't exist
    if [[ ! -f "run-jar.sh" ]]; then
        echo "  📝 Creating JAR run script..."
        
        TOPIC_TITLE=$(echo "$TOPIC" | sed 's/.*/\L&/; s/[a-z]/\U&/')
        
        cat > run-jar.sh << EOF
#!/bin/bash

# Java Fundamentals - $TOPIC_TITLE JAR Demo Runner
# This script builds a JAR file and runs the $TOPIC demonstration

echo "🚀 Java Fundamentals - $TOPIC_TITLE JAR Demo"
echo "$(printf '=%.0s' {1..50})"
echo "📁 Current directory: \$(pwd)"
echo ""

# Check if we're in the right directory
if [[ ! -f "pom.xml" ]]; then
    echo "❌ Error: pom.xml not found. Please run this script from the $TOPIC directory."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Error: Maven is not installed or not in PATH."
    echo "Please install Maven and try again."
    exit 1
fi

# Clean and package into JAR
echo "🔧 Building executable JAR file..."
mvn clean package -q

if [ \$? -ne 0 ]; then
    echo "❌ JAR build failed!"
    exit 1
fi

echo "✅ JAR build successful!"

# Find the executable JAR
JAR_FILE=\$(find target -name "*-executable.jar" | head -1)

if [[ ! -f "\$JAR_FILE" ]]; then
    echo "❌ Executable JAR not found!"
    exit 1
fi

echo "📦 JAR file: \$JAR_FILE"
echo "📏 JAR size: \$(ls -lh "\$JAR_FILE" | awk '{print \$5}')"
echo ""

# Run the JAR
echo "🎯 Running $TOPIC_TITLE Demo from JAR..."
echo "----------------------------------------"
java -jar "\$JAR_FILE"

if [ \$? -eq 0 ]; then
    echo ""
    echo "✅ $TOPIC_TITLE JAR demo completed successfully!"
else
    echo ""
    echo "❌ JAR execution failed!"
    exit 1
fi

echo ""
echo "📚 JAR Information:"
echo "   • JAR file location: \$JAR_FILE"
echo "   • To run directly: java -jar \$JAR_FILE"
echo "   • JAR contains all dependencies and can run anywhere with Java installed"
echo ""
echo "🎓 JAR Benefits:"
echo "   • Portable - runs on any system with Java"
echo "   • Self-contained - includes all dependencies"
echo "   • Easy distribution and deployment"
echo "   • Professional packaging for Java applications"
EOF

        chmod +x run-jar.sh
        echo "  ✅ JAR run script created for $TOPIC"
    else
        echo "  ⚠️ JAR run script already exists in $TOPIC"
    fi
    
    cd ..
    echo "  🎉 Completed processing $TOPIC"
    echo ""
done

echo "🎉 JAR packaging setup completed for all topics!"
echo ""
echo "📋 Available JAR commands for each topic:"
echo "   cd [topic] && ./run-jar.sh"
echo ""
echo "🚀 Test all JARs with:"
echo "   for topic in ${TOPICS[@]}; do cd \$topic && ./run-jar.sh && cd ..; done"