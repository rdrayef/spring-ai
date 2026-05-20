# ReadersBlog

Réseau social pour passionnés de lecture avec backend Spring Boot et frontend React/Vite.

## Stack

- Backend: Java 21, Spring Boot, Spring Security JWT, Spring Data JPA, Bean Validation, PostgreSQL, Multipart, Spring AI OpenAI
- Frontend: React, Vite, Axios, React Router

## Run With Docker Compose

From the project root:

```bash
docker compose up --build
```

This starts:

- PostgreSQL on `localhost:5432`
- Spring Boot backend on `localhost:8080`
- React frontend on `localhost:5173`

Default database values from [docker-compose.yml](/Users/macbook/Documents/Projects/readersblog/docker-compose.yml:1):

- Database: `readersblog`
- User: `postgres`
- Password: `postgres`
- Port: `5432`

If you want to pass an OpenAI key into the backend container, create a `.env` file from `.env.example` and set `OPENAI_API_KEY`.

If you only want PostgreSQL:

```bash
docker compose up -d postgres
```

## Run Backend

Requirements:

- Java 21
- Maven 3.9+
- Running PostgreSQL instance

Start the API:

```bash
./mvnw spring-boot:run
```

Optional environment variables:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=readersblog
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
export AI_CHAT_PROVIDER=none
export OPENAI_API_KEY=your_openai_api_key
```

Backend base URL: `http://localhost:8080`

Uploaded profile photos are stored locally in `uploads/profiles`.

## Run Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend URL: `http://localhost:5173`

The frontend expects the backend at `http://localhost:8080/api`.

## Main Features

- JWT authentication with register/login
- User profile management with local photo upload
- Follow/unfollow readers
- Books CRUD and search
- Personal library with reading status
- Reviews and ratings
- Public/private reading lists
- Social posts and comments
- Personalized recommendation endpoint using Spring AI with fallback text if no OpenAI key is configured

To enable real OpenAI recommendations instead of fallback text:

```bash
export AI_CHAT_PROVIDER=openai
export OPENAI_API_KEY=your_openai_api_key
```

## Example API Endpoints

Auth:

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/me`

Users:

- `GET /api/users/me`
- `PATCH /api/users/me`
- `POST /api/users/me/photo`
- `GET /api/users/{userId}/public`
- `POST /api/users/{userId}/follow`
- `POST /api/users/{userId}/unfollow`

Books:

- `GET /api/books?q=harry`
- `POST /api/books`
- `GET /api/books/{id}`
- `PUT /api/books/{id}`
- `DELETE /api/books/{id}`

Library:

- `GET /api/library`
- `POST /api/library`
- `DELETE /api/library?bookId=1`

Reviews:

- `GET /api/reviews/book/{bookId}`
- `POST /api/reviews`
- `PUT /api/reviews/{reviewId}`
- `DELETE /api/reviews/{reviewId}`

Reading lists:

- `GET /api/lists/me`
- `POST /api/lists`
- `POST /api/lists/{listId}/books`
- `GET /api/lists/public/{listId}`
- `GET /api/users/{userId}/lists/public`

Posts:

- `GET /api/posts/feed`
- `POST /api/posts`
- `POST /api/posts/{postId}/comments`

Recommendations:

- `GET /api/recommendations`

## Suggested Start Order

1. `docker compose up --build`

Or for local development:

1. `docker compose up -d postgres`
2. `./mvnw spring-boot:run`
3. `cd frontend && npm install && npm run dev`
