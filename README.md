# Spring-Boot-JWT-Authentication-REST-API-Security

Developed a secure REST API using **Java and Spring Boot**, implementing JWT (JSON Web Token)-based authentication and API security to protect application endpoints from unauthorized access.

### Key Features
- User Login and Credential Validation
- JWT Token Generation and Signature Verification
- Token Expiration and Validation
- Custom JWT Authentication Filter using `OncePerRequestFilter`
- REST API Endpoint Security
- Bearer Token Authentication
- Unauthorized Access Handling
- Secure HTTP Request Processing

### Technologies Used
- Java
- Spring Boot
- Spring Security
- Spring Web
- JWT (JSON Web Token)
- JJWT 0.12.6
- Maven
- Postman

### Security Workflow
1. Authenticate users through login credentials.
2. Generate a digitally signed JWT after successful authentication.
3. Include the JWT in subsequent API requests using the Authorization header.
4. Intercept incoming requests using a custom JWT filter.
5. Validate token signatures and expiration.
6. Allow valid requests and reject missing, invalid, or expired tokens.

### Project Objective
To understand and implement token-based authentication, REST API security, JWT validation, and secure request handling using the Spring Boot ecosystem.
