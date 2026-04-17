# Rate Limiting Implementation Details

## 1. RateLimiter.java
This class provides a simple, thread-safe, in-memory rate limiting mechanism. It uses a `ConcurrentHashMap` to track request counts and timestamps for each client (identified by a key, typically the client IP address).

- **maxRequests**: Maximum allowed requests per window.
- **windowSizeInMillis**: Time window in milliseconds.
- **isAllowed(String key)**: Checks if the client is allowed to make a request. Resets the counter if the window has expired.

## 2. RateLimitFilter.java
A custom servlet filter that applies the rate limiting logic to incoming HTTP requests.

- Instantiates a `RateLimiter` (5 requests per 60 seconds).
- For each request, extracts the client IP and checks if the request is allowed.
- If allowed, passes the request down the filter chain.
- If not, responds with HTTP 401 and a message.

## 3. RateLimiterDemoApplication.java
The main Spring Boot application class.

- Registers the `RateLimitFilter` as a bean using a `FilterRegistrationBean`.
- Applies the filter to all `/api/*` endpoints.

## 4. TestController.java
A simple REST controller for testing the rate limiter.

- Exposes `/api/test` endpoint that returns a success message if not rate limited.

## 5. pom.xml
Defines dependencies for Spring Boot 3.x and the web starter. No explicit servlet API dependency is needed, as Spring Boot provides the correct Jakarta API.

## 6. application.properties (optional)
You can set `server.port` or other Spring Boot properties here.

---

**This implementation is suitable for demonstration and local development. For production, use a distributed rate limiter and more robust client identification.**

