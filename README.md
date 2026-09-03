# 🎓 Student Management System

A Java/Maven project for managing student records and demonstrating a clean, package-ready Java application structure.

## 📌 Project Overview

**Student Management System** is a Java-based academic project focused on organizing student-management functionality in a maintainable Maven project.

### Highlights

- Java 11 project configuration
- Maven build lifecycle
- JAR packaging
- Source and Javadoc artifact generation
- MIT licensing metadata
- GitHub Package Registry configuration
- Standard Maven project structure

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 11 | Application code |
| Maven | Build and dependency management |
| GitHub Packages | Optional Maven artifact publishing |
| Javadoc | API documentation artifacts |

## 🚀 Build

Requirements:

- JDK 11+
- Apache Maven 3.8+

```bash
mvn clean package
```

The compiled JAR and generated source/Javadoc artifacts are placed in `target/`.

## 📦 Maven Coordinates

```text
groupId:    com.studentmanagement
artifactId: student-management-system
version:    1.0.0
packaging:  jar
```

## ☁️ Publish to GitHub Packages

The Maven configuration includes GitHub Packages distribution management.

Before publishing, authenticate Maven with a GitHub token that has permission to publish packages. Keep credentials outside the repository and never commit tokens to `pom.xml`, `settings.xml`, or source code.

```bash
mvn deploy
```

## 🧱 Project Structure

```text
Minor-project/
├── pom.xml          # Maven configuration
├── src/              # Java source and resources
├── target/           # Generated build output
└── README.md         # Project documentation
```

## 🔐 Security Note

Do not place real GitHub credentials in project files. Use Maven's local `settings.xml` or another secure credential mechanism for package publishing.

## 📄 License

MIT License.

## 👤 Author

**Harsh0675** — [GitHub](https://github.com/Harsh0675)
