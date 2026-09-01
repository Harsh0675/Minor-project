# Student Management System

A Java-based Student Management System project.

## Installation

### Using Maven

Add this dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.studentmanagement</groupId>
    <artifactId>student-management-system</artifactId>
    <version>1.0.0</version>
</dependency>
```

Configure authentication in your `.m2/settings.xml`:

```xml
<server>
    <id>github</id>
    <username>your-github-username</username>
    <password>your-github-token</password>
</server>
```

Add the repository to your `pom.xml`:

```xml
<repositories>
    <repository>
        <id>github</id>
        <url>https://maven.pkg.github.com/Harsh0675/Minor-project</url>
    </repository>
</repositories>
```

## Building

```bash
mvn clean package
```

## Publishing

To publish a new version:

1. Update the version in `pom.xml`
2. Create a new GitHub release
3. The GitHub Actions workflow will automatically publish the package

Or manually publish:

```bash
mvn deploy
```

## License

MIT License - see LICENSE file for details
