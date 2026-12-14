# Todo REST API with Docker Compose and H2

A Spring Boot Todo REST API and a separate H2 database server launched together with Docker Compose.

## Requirements
- Docker Desktop installed and running

## Start
From this folder run:
```bash
docker compose up --build -d
docker compose ps
docker compose logs -f todo-api
```
API base URL: `http://localhost:8080/api/todos`

H2 Console: `http://localhost:8082`  
JDBC URL: `jdbc:h2:tcp://localhost:9092/todos`  
Username: `sa`; password: leave blank.

## Endpoints
| Method | Endpoint | Action |
|---|---|---|
| GET | `/api/todos` | List todos |
| GET | `/api/todos/{id}` | Read one todo |
| POST | `/api/todos` | Create todo |
| PUT | `/api/todos/{id}` | Update todo |
| DELETE | `/api/todos/{id}` | Delete todo |

Example:
```bash
curl -X POST http://localhost:8080/api/todos -H "Content-Type: application/json" -d "{\"title\":\"Finish assignment\",\"completed\":false}"
```

## Stop
```bash
docker compose down
```
Remove containers and database data:
```bash
docker compose down -v
```

## Architecture
- `todo-api` builds and runs the Spring Boot app.
- `h2-db` runs H2 in server mode in a separate container.
- Both services share a Docker bridge network; the named volume persists database data.


## GitHub Actions: Build and push to Docker Hub

1. Create a Docker Hub repository named `todo-api`.
2. Create a Docker Hub access token.
3. In GitHub, open **Settings → Secrets and variables → Actions → New repository secret**.
4. Add `DOCKERHUB_USERNAME` with your Docker Hub username.
5. Add `DOCKERHUB_TOKEN` with the Docker Hub access token (not your account password).
6. Push to `main` or `master`, or run the workflow manually from the Actions tab.
7. The workflow publishes `latest` and a commit-SHA tag.

After the first successful run, add a badge at the top of this README, replacing the placeholders:

`![Docker Build and Push](https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/actions/workflows/dockerhub.yml/badge.svg)`
