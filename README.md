# Rate Limiting Spring Boot Application

This project demonstrates a simple rate limiting mechanism in a Spring Boot application using a custom servlet filter. The filter restricts the number of requests a client can make to specific endpoints within a defined time window.

## Features
- **Custom Rate Limiter**: Limits requests per client (by IP) using an in-memory counter.
- **Servlet Filter**: Applies rate limiting logic to all `/api/*` endpoints.
- **Spring Boot 3.x**: Uses Jakarta Servlet API and modern Spring Boot conventions.

## Project Structure
```
rate-limit/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── org/
        │       └── example/
        │           ├── RateLimiterDemoApplication.java
        │           └── ratelimit/
        │               ├── RateLimiter.java
        │               ├── RateLimitFilter.java
        │               └── TestController.java
        └── resources/
            └── application.properties (optional)
```

## How It Works

### 1. `RateLimiter.java`
A thread-safe, in-memory rate limiter. It tracks request counts per key (client IP) and resets the count after a configurable time window.
- `isAllowed(String key)`: Returns `true` if the request is allowed, otherwise `false`.

### 2. `RateLimitFilter.java`
A servlet filter that intercepts requests to `/api/*` endpoints. It uses `RateLimiter` to check if a request should be processed or rejected.
- If allowed, the request proceeds.
- If not, responds with HTTP 401 and a message "Too many requests".

### 3. `RateLimiterDemoApplication.java`
The main Spring Boot application class.
- Registers `RateLimitFilter` as a bean and applies it to `/api/*` endpoints.

### 4. `TestController.java`
A simple REST controller with a test endpoint `/api/test` to demonstrate rate limiting.

## How to Run
1. **Build the project:**
   ```
   mvn clean package
   ```
2. **Run the application:**
   ```
   mvn spring-boot:run
   ```
3. **Test the endpoint:**
   - Access `http://localhost:8080/api/test` in your browser or via `curl`.
   - After 5 requests per minute from the same IP, further requests will receive a 401 response.

## Configuration
- The rate limit (5 requests per 60 seconds) is hardcoded in `RateLimitFilter.java`:
  ```java
  private final RateLimiter rateLimiter = new RateLimiter(5, 60_000);
  ```
  You can adjust these values as needed.

- To change the server port, add the following to `src/main/resources/application.properties`:
  ```
  server.port=8081
  ```

## Dependencies
- Spring Boot Starter Web
- Java 17+

## Notes
- This implementation is for demonstration and development purposes. For production, consider distributed rate limiting solutions (e.g., Redis-backed) and more robust client identification.

