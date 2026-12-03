# Study Corner — Day 19

## Requirements

- Node.js 22.12+ (or compatible Angular 20 Node version)
- Java 17+
- Maven 3.6+

## Running the Project

### Terminal 1 — Backend

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### Terminal 2 — Frontend

```bash
cd frontend
npm install
npm start -- --port 4201
```

The frontend proxy targets http://localhost:8081. Open http://localhost:4201.

## Testing

Test: open a course while logged out; register with invalid values; register with a valid email and Study123 password; try duplicate email; login with wrong then correct password; open all three courses; logout and retry /course/1. The API rejects missing, invalid and expired JWTs independently of the Angular guard.

## Security Notes

Learning demo: accounts and signing key live in memory and reset on backend restart. JWT expires after one hour. localStorage is used for the lesson, not a production security recommendation. Use HTTPS, durable storage, secure key management, rate limits and an appropriate token storage strategy in production.
