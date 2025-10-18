# Maven Plugins

## Overview
Maven plugins extend the functionality of Maven. They are used to perform specific tasks during the build process, such as compiling code, running tests, and packaging applications.

## Commonly Used Plugins

### Compiler Plugin
The Maven Compiler Plugin is used to compile Java source code:
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.8.1</version>
    <configuration>
        <source>1.8</source>
        <target>1.8</target>
    </configuration>
</plugin>
```

### Surefire Plugin
The Maven Surefire Plugin is used to run unit tests:
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>2.22.2</version>
</plugin>
```

### Shade Plugin
The Maven Shade Plugin is used to create an uber-JAR (a JAR file containing all dependencies):
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.2.4</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals>
                <goal>shade</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

## Adding Plugins
Plugins are added to the `<build>` section of the `pom.xml` file:
```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.8.1</version>
        </plugin>
    </plugins>
</build>
```

## Resources
- [Maven Plugins](https://maven.apache.org/plugins/index.html)
- [Maven Compiler Plugin](https://maven.apache.org/plugins/maven-compiler-plugin/)
- [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)