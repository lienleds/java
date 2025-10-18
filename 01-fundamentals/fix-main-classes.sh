#!/bin/bash

# Fix main class names in all pom.xml files

declare -A CLASS_NAMES
CLASS_NAMES["variables"]="variables.VariablesDemo"
CLASS_NAMES["operators"]="operators.OperatorsDemo"  
CLASS_NAMES["controlflow"]="controlflow.ControlFlowDemo"
CLASS_NAMES["strings"]="strings.StringsDemo"
CLASS_NAMES["arrays"]="arrays.ArraysDemo"
CLASS_NAMES["methods"]="methods.MethodsDemo"

for TOPIC in "${!CLASS_NAMES[@]}"; do
    echo "🔧 Fixing main class in $TOPIC..."
    cd "$TOPIC"
    
    # Find and replace incorrect main class name
    sed -i '' "s/<mainClass>$TOPIC\.[^<]*<\/mainClass>/<mainClass>${CLASS_NAMES[$TOPIC]}<\/mainClass>/g" pom.xml
    
    cd ..
    echo "✅ Fixed $TOPIC"
done

echo "🎉 All main class names fixed!"