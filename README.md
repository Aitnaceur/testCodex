# Spring Security TP5 Sample

This project is a Spring Boot 3 / Java 17 application demonstrating form-based authentication with a database-backed user and role model. It is tailored for the TP5 exercise requirements.

## Requirements Recap
- Spring Boot 3.x, Java 17
- Form login with Spring Security using a custom `UserDetailsService`
- H2 in-memory database with JPA entities `AppUser` and `AppRole`
- Seeded users/roles: `user1/user` (ROLE_USER) and `admin1/admin1` (ROLE_USER + ROLE_ADMIN)

## Getting Started
```bash
mvn spring-boot:run
```
Then open <http://localhost:8080/> and sign in with one of the default accounts.

### Default Accounts
| Username | Password | Roles             |
|----------|----------|-------------------|
| user1    | user     | ROLE_USER         |
| admin1   | admin1   | ROLE_ADMIN, ROLE_USER |

> **Security note:** the project uses `NoOpPasswordEncoder` to match TP instructions. This encoder stores passwords in plain text and MUST NOT be used in production.

### H2 Console
The in-memory H2 console is available at `/h2-console` after logging in. JDBC URL: `jdbc:h2:mem:testdb`.

## Running Tests
```bash
mvn test
```

> **Note:** The first execution downloads dependencies from Maven Central. Ensure the environment has outbound internet access or a pre-populated Maven cache; otherwise the build may fail with HTTP 403/401 errors during dependency resolution.

## Initialize and Push to GitHub
```bash
chmod +x scripts/repo_init.sh
GIT_REMOTE_URL=git@github.com:<YOUR_USER>/<YOUR_REPO>.git ./scripts/repo_init.sh
```

The helper script creates the Git repository (if needed), adds a default `.gitignore`, commits the project, and pushes to the configured remote.
