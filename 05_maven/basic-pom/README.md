# Basic POM

## Overview
The `pom.xml` (Project Object Model) file is the core of a Maven project. It contains information about the project and configuration details for building the project.

### Example POM File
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

### Key Sections
- `<groupId>`: The unique identifier for your project’s group.
- `<artifactId>`: The name of the project.
- `<version>`: The version of the project.
- `<dependencies>`: Lists the libraries your project depends on.

### Resources
- [Maven POM Reference](https://maven.apache.org/pom.html)