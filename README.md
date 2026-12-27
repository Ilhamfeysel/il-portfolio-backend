# AI-Powered Developer Portfolio — Backend

A REST API built with Java and Spring Boot that powers my personal developer portfolio. The application provides AI-powered conversations, CV request processing, token-based PDF downloads, and automated email notifications.

The project demonstrates backend development, REST API design, external service integration, automated testing, and cloud deployment.

## Project Links

- **Live application:** [Developer Portfolio](https://ilhamdev-portfolio.up.railway.app)
- **Frontend repository:** [il-portfolio-frontend](https://github.com/Ilhamfeysel/il-portfolio-frontend)

## Features

- **AI Portfolio Assistant:** Google Gemini integration for answering questions about my professional background, technical skills, education, and projects.
- **Conversation Management:** Maintains conversational context with automatic session expiration.
- **CV Request Processing:** Processes and validates CV requests submitted by visitors.
- **Token-Based Downloads:** Generates temporary, single-use tokens for CV downloads.
- **Email Notifications:** Sends automated notifications through the Resend REST API.
- **Rate Limiting:** Restricts repeated requests to reduce API abuse.
- **Error Handling:** Handles invalid requests and external service failures.
- **Fault Tolerance:** Allows CV downloads to continue even when email notifications fail.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| Spring Boot | Application framework |
| Spring MVC | REST API development |
| Jakarta Validation | Request validation |
| Google Gemini API | AI-powered conversations |
| Resend API | Email notifications |
| JUnit | Automated testing |
| Mockito | Unit testing and mocking |
| MockMvc | Controller testing |
| Maven | Build and dependency management |
| Railway | Cloud deployment |
| Git & GitHub | Version control |

## Application Architecture

```text
React + TypeScript Frontend
            |
         REST API
            |
    Spring Boot Controllers
            |
       Service Layer
            |
    +-------+--------+
    |       |        |
  Gemini  Resend   CV Download
    API     API    Token Service
```

The backend follows a layered architecture that separates HTTP request handling, business logic, and external service integrations.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/chat` | Send a message to the AI assistant |
| POST | `/api/cv/request` | Submit a CV request |
| GET | `/api/cv/download?token=...` | Download the CV using a valid token |

## Project Structure

```text
src/
├── main/
│   ├── java/com/ilham/portfolio/
│   │   ├── controller/
│   │   └── service/
│   └── resources/
│       ├── cv/
│       └── application.properties
└── test/
```

## Getting Started

### Prerequisites

- Java 17 or later
- Google Gemini API key
- Resend API key

### Installation

```bash
git clone https://github.com/Ilhamfeysel/il-portfolio-backend.git
cd il-portfolio-backend
```

### Environment Variables

Configure the following environment variables before starting the application.

| Variable | Description |
|---|---|
| `GEMINI_API_KEY` | Google Gemini API key |
| `RESEND_API_KEY` | Resend API key |
| `RESEND_FROM_EMAIL` | Email sender address |
| `CV_NOTIFICATION_EMAIL` | Recipient of CV notifications |
| `ALLOWED_ORIGIN` | Allowed frontend origin |
| `PORT` | Optional server port |
| `CV_FILE_PATH` | Optional classpath location of the CV |

Credentials and API keys must never be committed to version control.

### Run Locally

```bash
./mvnw spring-boot:run
```

The application runs on `http://localhost:8080` by default.

### Run Tests

```bash
./mvnw clean test
```

### Production Build

```bash
./mvnw clean package
```

## Security and Reliability

- Environment-based credential management
- Configurable CORS policy
- Input validation
- API rate limiting
- Expiring, single-use download tokens
- External API timeout handling
- Independent CV download and email notification functionality

Conversation sessions, rate limits, and download tokens are currently managed in memory.

## Engineering Decisions

### REST-Based Email Integration

Resend is used instead of traditional SMTP to simplify cloud deployment and avoid SMTP connectivity limitations.

### Classpath-Based CV Storage

The CV is packaged inside the Spring Boot executable JAR, ensuring that the document remains available in production without requiring additional persistent storage.

### Independent Email and Download Processing

Email notification failures do not prevent visitors from downloading the CV, improving the reliability of the request process.

### Separate Frontend and Backend

The frontend and backend are maintained in separate repositories and deployed independently, providing clear separation of responsibilities.

## Deployment

The backend is deployed on Railway with automatic deployments from the GitHub main branch.

Production configuration is managed through environment variables, and communication with the frontend takes place through HTTPS.

## Future Improvements

- Persistent conversation storage
- Distributed rate limiting
- Expanded integration test coverage
- Application monitoring and observability
- Streaming AI responses

## Repository Privacy

This repository is private because it contains personal CV documents. The frontend repository and deployed portfolio are available for public viewing.

## Author

**Ilham Feysel**

Full-Stack Software Developer focused on Java, Spring Boot, React, and TypeScript.

- [Portfolio](https://ilhamdev-portfolio.up.railway.app)
- [GitHub](https://github.com/Ilhamfeysel)
