# Study Corner — Day 19
Requirements: Node.js 22.12+ (or compatible Angular 20 Node version), Java 17+, Maven 3.6+.

Terminal 1: `cd backend` then `mvn spring-boot:run`.
Terminal 2: `cd frontend` then `npm install` and `npm start`.
Open http://localhost:4200. If busy, use `npm start -- --port 4201`.

Test: open a course while logged out; register with invalid values; register with a valid email and Study123 password; try duplicate email; login with wrong then correct password; open all three courses; logout and retry /course/1. The API rejects missing, invalid and expired JWTs independently of the Angular guard.

Learning demo: accounts and signing key live in memory and reset on backend restart. JWT expires after one hour. localStorage is used for the lesson, not a production security recommendation. Use HTTPS, durable storage, secure key management, rate limits and an appropriate token storage strategy in production.
