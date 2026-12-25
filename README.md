# RestTemplate to RestClient

Runnable Java 21 / Spring Framework 6.2 sample.

## Run

```bash
mvn clean test
```

No external service is needed. Tests use Spring's `MockRestServiceServer`.

## Coverage

- GET and JSON response mapping with both clients
- POST and JSON request body with both clients
- Custom `X-Correlation-Id` header with both clients
- HTTP 404 exception behavior with both clients
- `RestClient.create(existingRestTemplate)` migration bridge

## Migration bridge

`RestClient.create(RestTemplate)` reuses the supplied template's request factory
and message converters. Bind `MockRestServiceServer` to the `RestTemplate` before
creating the `RestClient` when testing this bridge.

This is a focused Spring Framework sample, not a Spring Boot application. It keeps
the HTTP client setup explicit. `RestClient` is synchronous; use `WebClient` when
reactive, non-blocking communication is required.

When migrating production clients, separately verify interceptors, TLS, timeouts,
connection pooling, error handling and custom request behavior.
