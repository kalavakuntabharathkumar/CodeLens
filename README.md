# CodeLens — Dependency and Call-Graph Explorer

A small Spring Boot service that scans Java source directories, records discovered methods and method-call references, and exposes the results through REST endpoints.

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8+

## Run
1. Create a MySQL user/database, or allow the configured user to create `codelens`.
2. Set `DB_URL`, `DB_USER`, and `DB_PASSWORD` if your local settings differ.
3. Start the service:

```bash
mvn spring-boot:run
```

The API is available at `http://localhost:8080`.

## REST API

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/analyses` | Scan a local Java source directory |
| GET | `/api/analyses` | List analyses |
| GET | `/api/analyses/{id}` | Get one analysis |
| GET | `/api/analyses/{id}/methods` | List detected methods |
| GET | `/api/analyses/{id}/calls` | List detected call references |
| GET | `/api/analyses/{id}/unused` | List methods not seen as called |

Example request:

```json
{"name":"Sample service","sourcePath":"C:/work/sample/src"}
```

## Notes on parser accuracy
This project uses a lightweight regular-expression scanner to keep the implementation approachable. It is useful for simple source exploration, but it is not a compiler-grade Java parser: overloads, nested classes, annotations, lambdas, and complex formatting can affect results. The unused-method result is therefore a heuristic and should be reviewed before acting on it.

## Tests and coverage
Run `mvn test`. JaCoCo writes its HTML report to `target/site/jacoco/index.html`.

## Data model
`analysis_projects` stores scan metadata, `code_methods` stores method declarations, and `call_edges` stores discovered call references.
