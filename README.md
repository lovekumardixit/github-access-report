# GitHub Access Report

## Overview

This Spring Boot application connects to the GitHub REST API and generates an access report for a GitHub organization. It retrieves all repositories, fetches collaborators for each repository, and returns a JSON response that maps users to the repositories they can access along with their permission level.

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- WebClient
- Maven
- Lombok

---

## Prerequisites

- Java 21
- Maven
- GitHub Personal Access Token (PAT)

---

Screenshots!
<img width="1513" height="725" alt="1" src="https://github.com/user-attachments/assets/d085fced-5b3f-4360-8d7e-63eb7594f6ed" />
<img width="1518" height="733" alt="2" src="https://github.com/user-attachments/assets/41ebb0dc-969b-4dfa-893a-a523edad560a" />



## Configuration

Set the following environment variable before running the application.

```
GITHUB_TOKEN=your_github_personal_access_token
```

`application.yml`

```yaml
github:
  base-url: https://api.github.com
  token: ${GITHUB_TOKEN}
```

---

## Build and Run

Build the project

```bash
mvn clean install
```

Run the application

```bash
mvn spring-boot:run
```

Or

```bash
java -jar target/github-access-report-0.0.1-SNAPSHOT.jar
```

---

## API Endpoint

**GET**

```
/report?organization={organizationName}
```

Example

```
GET http://localhost:8080/report?organization=mg-ol-org
```

---

## Sample Response

```json
{
  "userAccess": {
    "lav": [
      {
        "repositoryName": "backend-api",
        "permission": "admin"
      },
      {
        "repositoryName": "ai-service",
        "permission": "write"
      }
    ],
    "john": [
      {
        "repositoryName": "frontend",
        "permission": "read"
      }
    ]
  }
}
```

---

## Authentication

The application authenticates with GitHub using a Personal Access Token (PAT). The token is read from the `GITHUB_TOKEN` environment variable and is not stored in the source code.

Required scopes:

- repo
- read:org

---

## Design Decisions

- Used WebClient for GitHub API communication.
- Used DTOs to map GitHub API responses.
- Used CompletableFuture with a fixed thread pool to fetch collaborators in parallel.
- Added global exception handling for consistent error responses.

---

## Error Response

```json
{
  "status": 404,
  "message": "GitHub API Error: 404 NOT_FOUND",
  "timestamp": "2026-07-22T15:20:10"
}
```
