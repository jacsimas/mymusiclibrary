# My Awesome Music Library

This is a personal backend project I've been working on to practise Java and Spring Boot. The idea is to have a shared music library where users can browse songs, albums and artists and save their own favourite songs. Administrators can manage the shared catalogue.

The project is still in development. I have focused mainly on the backend, authentication, authorisation and working with a relational database.

## Technologies

Java 25, Spring Boot 4.1.0, Spring Security, Spring Data JPA (Hibernate), PostgreSQL 17, Docker, Maven, JUnit and Mockito.

## What's implemented

- HTTP Basic authentication using BCrypt password hashes and USER/ADMIN roles.
- Public access to the music catalogue and admin-only catalogue write operations.
- Creating, listing, updating and deleting songs.
- Searching songs by exact title, filtering by artist and retrieving songs by ID.
- Creating and listing albums and artists.
- Adding and listing a user's own favourite songs, and listing their favourite albums.
- Basic duplicate checks and JPA uniqueness constraints for usernames and user/song or user/album combinations.
- Manual song response mapping in one endpoint and a small request record for adding favourite songs.
- Two unit tests for song retrieval and a Spring application context test.

These features are present in the source code. I have not completed a fresh end-to-end test run of this version.

## Running locally

You need JDK 25 and Docker (or a local PostgreSQL instance).

1. Set `DB_PASSWORD` to a disposable local database password, then start PostgreSQL:

   ```bash
   export DB_PASSWORD='your-local-password'
   docker compose -f compose.mymusiclibrary.yml up -d
   ```

2. Set the application environment variables (in the terminal or IntelliJ run configuration):

   ```bash
   export DB_URL=jdbc:postgresql://localhost:5434/mymusiclibrary_db
   export DB_USERNAME=myuser
   ```

   On Windows PowerShell, use `$env:DB_PASSWORD = 'your-local-password'` and the corresponding `$env:DB_URL` and `$env:DB_USERNAME` assignments instead of `export`.

3. Start the application with `bash mvnw spring-boot:run` (or `mvnw.cmd spring-boot:run` on Windows), or run the main class in IntelliJ.

Hibernate is configured with `ddl-auto=update`. There is no seed data or registration endpoint yet. To test protected endpoints, run the `PasswordGenerator` class to generate a BCrypt hash for the example password `testpassword`, then insert a disposable user into PostgreSQL:

```sql
INSERT INTO users (username, password, role)
VALUES ('testuser', 'PASTE_BCRYPT_HASH_HERE', 'USER');
```

Repeat with a different username and `ADMIN` role for an admin account. Use HTTP Basic in Postman with the username and original password, not the hash. Existing PostgreSQL volumes retain their original database credentials.

## Main endpoints

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | `/library/songs` | Public |
| GET | `/library/albums` | Public |
| GET | `/library/artists` | Public |
| GET | `/library/{id}` | Public |
| GET | `/library/by-id/{id}` | Public (song response DTO) |
| GET | `/library/filter-songs-by-title?title=Example` | Public |
| GET | `/library/filter-songs-by-artist?id=1` | Public |
| POST | `/api/add-artist` | Admin |
| POST | `/api/add-album` | Admin |
| POST | `/api/songs/add-song` | Admin |
| PUT | `/api/songs/update-song` | Admin |
| PUT | `/api/songs/update-song-title-by-id` | Admin |
| DELETE | `/api/songs/delete-song/{id}` | Admin |
| GET | `/api/favorite-songs/list` | Authenticated USER or ADMIN |
| POST | `/api/favorite-songs/add-to-favorites` | Authenticated USER or ADMIN |
| GET | `/api/favorite-albums/list` | Authenticated USER or ADMIN |

To add a favourite song, send `{"songId": 1}` with an existing song ID. The user is identified on the server from the authentication context.

## What's still in development

- `LoginController`: I have started implementing custom authentication, but the endpoint is disabled for now. I want to move away from HTTP Basic towards session-based or token-based authentication.
- `AppUserPrincipal`: not integrated into the authentication flow; its authorities method is unfinished. The application currently uses Spring Security's built-in user details.
- User registration and account management are not implemented.
- Adding and removing favourite albums and removing favourite songs are not implemented yet.
- Album and artist updates and deletions are not implemented.
- DTOs and mapping are only partially implemented. `CreateSongRequest` is not connected to the song creation endpoint, and most catalogue endpoints still use entities directly.
- Input validation and error handling need further work, particularly for song creation and full updates. Some duplicate or missing-record cases return messages rather than suitable HTTP error codes.
- Database references currently use scalar IDs. Foreign key constraints, handling dependent records during deletion, and database migrations still need work. The declared uniqueness constraints should be verified against the actual database.
- More automated and integration tests are needed.

This is a learning project, not a production-ready application. HTTP Basic and the current CSRF configuration are intended for local development.

## Tests

Run the service unit tests with `bash mvnw -Dtest=SongServiceImplTests test` (or use `mvnw.cmd` on Windows). The full context test requires the database and application environment variables to be configured.
