# twitter-clone-api

A small Twitter-like app: a REST API built with Spring Boot and a single-page frontend served by the same application.

## Features

- Register and log in with JWT authentication
- Feed with everyone's tweets, newest first
- Tweet, like, retweet and comment

## Tech Stack

Java 17, Spring Boot, Spring Security (JWT), Spring Data JPA, PostgreSQL, Maven, plain HTML/CSS/JavaScript

## Getting Started

You need Java 17, Maven and a running PostgreSQL.

1. Create the database:
   ```sql
   CREATE DATABASE twitter_clone_api_db;
   ```
2. Put your database password in `application-local.properties` in the project root (ignored by git), or set `DB_PASSWORD`:
   ```properties
   spring.datasource.password=your-password
   ```
   The username is `postgres`; change it in `src/main/resources/application.properties` if needed.
3. Start the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open http://localhost:9000

Set the `JWT_SECRET` environment variable (at least 32 characters) to keep users logged in across restarts. Without it, a random key is generated on every start. Tokens expire after 24 hours.

## API

Every endpoint except `/register` and `/login` needs the header `Authorization: Bearer <token>`.

| Method | Path | Description |
|---|---|---|
| POST | `/register` | Create an account (`username`, `email`, `password`) |
| POST | `/login` | Returns a token. Send the email in the `username` field |
| GET | `/me` | Current user's id and email |
| GET | `/tweet` | Feed with likes, retweets and comments |
| POST | `/tweet` | Create a tweet (`content`) |
| GET | `/tweet/findById/{id}` | Get one tweet |
| GET | `/tweet/findByUserId/{userId}` | Get a user's tweets |
| PATCH | `/tweet/{id}` | Update your tweet (`content`) |
| DELETE | `/tweet/{id}` | Delete your tweet |
| POST | `/comment` | Add a comment (`content`, `tweetId`) |
| PUT | `/comment/{id}` | Update your comment (`content`) |
| DELETE | `/comment/{id}` | Delete a comment (comment or tweet owner) |
| POST | `/like` | Like a tweet (`tweetId`) |
| POST | `/dislike` | Remove a like (`tweetId`) |
| POST | `/retweet` | Retweet (`tweetId`) |
| DELETE | `/retweet/{id}` | Remove your retweet |

A Postman collection is included: `twitter-clone-api.postman_collection.json`.

## Tests

```bash
mvn test
```

The unit tests use mocks. The application context test needs the database to be running.
