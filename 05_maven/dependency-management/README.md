# Dependency Management in Maven

## Overview
Dependency management is one of the core features of Maven. It allows you to manage the libraries and frameworks your project depends on, ensuring compatibility and reducing conflicts.

## Adding Dependencies
Dependencies are added to the `pom.xml` file. For example:

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-core</artifactId>
        <version>5.3.10</version>
    </dependency>
</dependencies>
```

## Transitive Dependencies
Maven automatically resolves transitive dependencies. For example, if `spring-core` depends on `commons-logging`, Maven will include `commons-logging` in your project.

## Dependency Scope
Maven provides different scopes for dependencies:
- **compile**: Default scope, available in all build phases.
- **provided**: Available at compile-time but not included in the final package.
- **runtime**: Required for execution but not for compilation.
- **test**: Available only during testing.
- **system**: Similar to provided but requires an explicit path.
- **import**: Used for dependency management in multi-module projects.

Example:
```xml
<dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
</dependency>
```

## Excluding Transitive Dependencies
To exclude a transitive dependency:
```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-core</artifactId>
    <version>5.3.10</version>
    <exclusions>
        <exclusion>
            <groupId>commons-logging</groupId>
            <artifactId>commons-logging</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

## Dependency Management Section
The `<dependencyManagement>` section is used to define dependency versions for child modules in a multi-module project:
```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework</groupId>
            <artifactId>spring-core</artifactId>
            <version>5.3.10</version>
        </dependency>
    </dependencies>
</dependencyManagement>
```

## Resources
- [Maven Dependency Mechanism](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)
- [Maven Central Repository](https://search.maven.org/)