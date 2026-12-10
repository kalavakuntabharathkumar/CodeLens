# CodeLens — Dependency and Call-Graph Explorer

CodeLens is a Java 17 / Spring Boot REST service for scanning local Java source folders and exploring discovered classes, methods, and method-call references. MySQL stores scan metadata and results; Spring caching avoids repeating the database lookup for method lists.

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8+

## Start
Create a MySQL account and set environment variables if needed:

```bash
# Windows PowerShell
$env:DB_URL="jdbc:mysql://localhost:3306/codelens?createDatabaseIfNotExist=true"
$env:DB_USER="root"
$env:DB_PASSWORD="your-password"
mvn spring-boot:run
```

## API (six endpoints)

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/analyses` | Analyze a local Java source directory |
| GET | `/api/analyses` | List analyses |
| GET | `/api/analyses/{id}` | Get analysis metadata |
| GET | `/api/analyses/{id}/methods` | List methods |
| GET | `/api/analyses/{id}/calls` | List call references |
| GET | `/api/analyses/{id}/unused` | List methods not observed as called |

Example POST body:

```json
{"name":"Sample service","sourcePath":"C:/work/sample/src"}
```

## Tests
`mvn test` runs the JUnit suite. JaCoCo HTML output is written to `target/site/jacoco/index.html`.

## Important limitation
The parser is a deliberately small regex-based scanner, not a full Java AST. It works best on straightforward source code. It may miss calls across classes and can misclassify overloads, constructors, lambdas, reflection, framework entry points, and methods called from other files. Treat unused-method results as review hints, not proof. Never expose the filesystem scan endpoint to untrusted callers.
