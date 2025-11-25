# Backend (Spring Boot) - NASA APOD Explorer

## Requirements
- Java 17+
- Maven

## Run
Set the environment variable NASA_API_KEY (optional, DEMO_KEY used by default):
```bash
export NASA_API_KEY=YOUR_KEY
mvn spring-boot:run
```

API endpoints:
- GET /api/apod/today
- GET /api/apod?date=YYYY-MM-DD
- GET /api/apod/recent?count=10
- GET /api/apod/range?start=YYYY-MM-DD&end=YYYY-MM-DD
