# Online Bookstore

## Prerequisites
1. **Java 17** or higher.
2. **PostgreSQL** installed and running.

## Database Setup
Before running the application, you **MUST** create the database in PostgreSQL.

1. Open pgAdmin or your terminal.
2. Run the following SQL command:
   ```sql
   CREATE DATABASE bookstore;
   ```
3. Ensure your username is `postgres` and password is `Pa$$word` (as configured in `src/main/resources/application.properties`).

## Running the Application
### Using IDE (IntelliJ / Eclipse)
1. Import the project as a **Maven Project**.
2. Locate `src/main/java/com/example/bookstore/OnlineBookstoreApplication.java`.
3. Right-click and select **Run 'OnlineBookstoreApplication'**.

### Using Command Line
```sh
./mvnw spring-boot:run
```

## Troubleshooting
- **Database Connection Error**: Ensure PostgreSQL is running on port 5432 and the `bookstore` database exists.
- **Port In Use**: If port 8080 is taken, change it in `application.properties`: `server.port=8081`.
