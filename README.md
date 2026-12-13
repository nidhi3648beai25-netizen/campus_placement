# Campus Placement Cell & Smart Recruitment Management System

This is the first working build of the final-evaluation project. It preserves the existing console placement workflow and adds a clean application entry point plus the first MySQL/JDBC module (Student CRUD).

## Requirements
- JDK 8 or later (JDK 17 recommended)
- MySQL Server 8.x
- MySQL Connector/J
- VS Code with the Java Extension Pack (optional but recommended)

## Project structure
- `src/placement`: existing project models and services, plus `Main` and `MenuManager`
- `src/placement/database`: JDBC connection and Student CRUD DAO
- `database/placement_db.sql`: complete initial relational schema
- `config.properties.example`: database configuration template
- `lib/`: place the MySQL Connector/J JAR here

## 1. Set up MySQL
1. Start MySQL Server.
2. Open MySQL Workbench or the MySQL command line.
3. Execute the complete script `database/placement_db.sql`.
4. Copy `config.properties.example` to `config.properties`.
5. Edit `config.properties` and enter your own MySQL username and password. Do not share or commit this file.

## 2. Add the JDBC driver
Download MySQL Connector/J from the official MySQL website. Put the downloaded `mysql-connector-j-<version>.jar` file inside the `lib` folder. VS Code is configured to detect JAR files in `lib`.

## 3. Run in VS Code
Open the `CampusPlacement_Final` folder in VS Code. Allow the Java extension to import the project, then run `src/placement/Main.java`.

## 4. Run from Windows terminal
From the project root:

```bat
mkdir out
javac -cp "lib\\*" -d out src\\placement\\*.java src\\placement\\database\\*.java
java -cp "out;lib\\*" placement.Main
```

## 5. Run from macOS/Linux terminal
From the project root:

```bash
mkdir -p out
javac -cp 'lib/*' -d out src/placement/*.java src/placement/database/*.java
java -cp 'out:lib/*' placement.Main
```

## What works in this first build
- The original console placement workflow is preserved.
- `Main.java` is now the single application entry point.
- The old menu code has been moved out of `ReportService` into `MenuManager`.
- Main menu option **23 – MySQL Student CRUD (JDBC)** provides connection testing, insert, list, search, update and delete operations for students.
- `StudentDAO` uses `PreparedStatement`, `ResultSet`, typed getters and try-with-resources.
- The SQL script creates the initial tables and foreign-key relationships for the full placement workflow.

## Current limitation / next milestone
Only the Student module is connected to JDBC in this first build. The other existing placement features still use the original in-memory collections. The next build will add the remaining DAO classes and connect company, job, application, interview, offer and placement operations to MySQL. JDBC runtime operations require MySQL Server, the schema script and Connector/J to be configured locally.
