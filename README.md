# CruiseCompany
This is my final project that I had to create while completing the Java course at EPAM.

For writing was used:
- Java Servlet API;
- Log4j;
- PostgreSQL

## Database configuration

Connection settings are in `src/main/resources/DBConnect.properties`. The password is not stored in the repository; set it with an environment variable before starting the server:

```bash
export DB_PASSWORD=your_password
```

Other settings can be overridden the same way: `DB_USER`, `DB_NAME`, `DB_HOST`, `DB_PORT`.
The schema and test data are in `database/schema.sql` and `database/data.sql`.

## Known limitations

This is a learning project from 2022–2023. What I would do differently today:

- hash passwords with bcrypt or Argon2 and a per-user salt instead of SHA-256 with a fixed salt
- use one servlet API consistently (the code mixes `javax` and `jakarta` imports)
- use a framework (Spring Boot) instead of plain servlets and JSP
