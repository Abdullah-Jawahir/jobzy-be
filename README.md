# JobZy Backend

Job Aggregation Platform Backend API built with Spring Boot 3.2 and Java 21.

## Prerequisites

- Java 21 JDK
- Maven 3.9+

## Quick Start

### 1. Build the project

```bash
mvn clean install
```

### 2. Run the application

```bash
mvn spring-boot:run
```

The server will start on `http://localhost:8080`

### 3. Access H2 Console (Development)

- URL: <http://localhost:8080/h2-console>
- JDBC URL: `jdbc:h2:mem:jobzydb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Authentication

- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/me` - Get current user info (requires auth)

### Jobs

- `GET /api/jobs` - Get all jobs (supports filtering and pagination)
- `GET /api/jobs/{id}` - Get job by ID
- `GET /api/jobs/search?keyword={keyword}` - Search jobs
- `GET /api/jobs/matches` - Get matched jobs for current user (requires auth)

### Applications

- `GET /api/applications` - Get user applications (requires auth)
- `POST /api/applications` - Submit application (requires auth)
- `GET /api/applications/{id}` - Get application details (requires auth)
- `PATCH /api/applications/{id}/status` - Update application status (requires auth)
- `DELETE /api/applications/{id}` - Delete application (requires auth)

### User Profile

- `GET /api/users/profile` - Get user profile (requires auth)
- `PUT /api/users/profile` - Update user profile (requires auth)
- `GET /api/users/preferences` - Get user preferences (requires auth)
- `PUT /api/users/preferences` - Update user preferences (requires auth)
- `PUT /api/users/skills` - Update user skills (requires auth)

## Sample Credentials

You can login with these sample users:

- Email: `john.doe@example.com`, Password: `password`
- Email: `jane.smith@example.com`, Password: `password`
- Email: `admin@jobzy.com`, Password: `password`

## Authentication

All protected endpoints require a Bearer token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

Get your token by calling `/api/auth/login` or `/api/auth/register`.

## Database

The application uses H2 in-memory database for development. The database is populated with sample data on startup from `data.sql`.

## Project Structure

```
backend/
├── src/main/java/com/jobzy/
│   ├── JobzyApplication.java          # Main application class
│   ├── config/                        # Configuration classes
│   │   ├── SecurityConfig.java        # Security configuration
│   │   └── CorsConfig.java            # CORS configuration
│   ├── controller/                    # REST Controllers
│   ├── service/                       # Business logic
│   ├── repository/                    # Data access layer
│   ├── model/                         # Domain entities
│   ├── dto/                           # Data Transfer Objects
│   └── security/                      # Security components
└── src/main/resources/
    ├── application.properties         # Application configuration
    └── data.sql                       # Sample data
```

## Technologies Used

- **Spring Boot 3.2.2** - Framework
- **Java 21** - Programming language
- **Spring Data JPA** - Data access
- **Spring Security** - Authentication & authorization
- **JWT** - Token-based authentication
- **H2 Database** - In-memory database
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

## API Response Format

### Success Response

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "timestamp": "2026-02-01T10:30:00"
}
```

### Error Response

```json
{
  "success": false,
  "message": "Error message",
  "data": null,
  "timestamp": "2026-02-01T10:30:00"
}
```

## Features

- ✅ JWT-based authentication
- ✅ User registration and login
- ✅ Job listing with filters and pagination
- ✅ Job search functionality
- ✅ Skill-based job matching
- ✅ Fit score calculation
- ✅ Application tracking
- ✅ User profile management
- ✅ User preferences
- ✅ CORS configuration for frontend
- ✅ Sample data for testing

## Configuration

Edit `src/main/resources/application.properties` to customize:

- Server port
- Database settings
- JWT secret and expiration
- File upload limits
- Logging levels

## Future Enhancements

- PostgreSQL integration for production
- Resume upload and parsing
- Email notifications
- WebSocket for real-time updates
- Redis caching
- Elasticsearch for advanced search
- Job scraping integration

## Support

For issues or questions, please refer to the documentation in the `/docs` folder.
