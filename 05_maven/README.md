# Maven Example

## Overview
Maven is a powerful build automation tool used primarily for Java projects. It simplifies the process of managing project dependencies, building, and deploying applications.

## Key Features
- Dependency management
- Build lifecycle management
- Plugin support
- Project structure standardization

## Example: Creating a Simple Maven Project

### Step 1: Create a Maven Project
Run the following command to create a Maven project:
```bash
mvn archetype:generate -DgroupId=com.example -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
```

### Step 2: Navigate to the Project Directory
```bash
cd my-app
```

### Step 3: Build the Project
Use the following command to compile the project:
```bash
mvn compile
```

### Step 4: Run the Application
Execute the application using:
```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

### Step 5: Package the Application
To create a JAR file, run:
```bash
mvn package
```

## Project Structure
After creating the Maven project, the structure will look like this:
```
my-app
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── example
│   │               └── App.java
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── AppTest.java
```

## pom.xml
The `pom.xml` file is the core of a Maven project. It contains information about the project and configuration details for building the project.

Example `pom.xml`:
```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>my-app</artifactId>
    <version>1.0-SNAPSHOT</version>
    <dependencies>
        <!-- Add dependencies here -->
    </dependencies>
</project>
```

## Resources
- [Maven Documentation](https://maven.apache.org/guides/index.html)
- [Maven Central Repository](https://search.maven.org/)