# Example: Using Maven Commands

## Overview
This example demonstrates how to use common Maven commands to manage a simple Java project.

### Step 1: Create a Maven Project
Run the following command to generate a new Maven project:
```bash
mvn archetype:generate -DgroupId=com.example -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
```

### Step 2: Navigate to the Project Directory
```bash
cd my-app
```

### Step 3: Compile the Project
Compile the source code using:
```bash
mvn compile
```

### Step 4: Run Tests
Run the unit tests included in the project:
```bash
mvn test
```

### Step 5: Package the Application
Package the compiled code into a JAR file:
```bash
mvn package
```
The JAR file will be located in the `target/` directory.

### Step 6: Install the Package Locally
Install the JAR file into your local Maven repository:
```bash
mvn install
```

### Step 7: Clean the Project
Remove the `target/` directory and clean up the project:
```bash
mvn clean
```

### Resources
- [Maven Command Line Reference](https://maven.apache.org/ref/current/maven-embedder/cli.html)