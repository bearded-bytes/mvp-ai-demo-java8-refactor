# Environment Status Dashboard

A real-time dashboard for visualizing deployment status across multiple services and environments - built with **Java 8** and Spring Boot.

## Tech Stack

- **Java 8** (OpenJDK 1.8.0)
- **Spring Boot 2.7.18** (Java 8 compatible)
- **Thymeleaf** (server-side templating)
- **Bootstrap 5** (responsive CSS framework)
- **Maven** (dependency management)

## Features

- Multi-environment grid view (Development → Staging → Production)
- Service health status with color coding (Healthy, Degraded, Down)
- Version drift detection and warnings
- Relative deployment timestamps ("2 hours ago", "1 day ago")
- Last deployer attribution
- Responsive design optimized for desktop (1280px+)

## Prerequisites

- Java 8 (JDK 1.8)
- Maven 3.x

## Building the Application

```bash
mvn clean install
```

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:5173**

## Project Structure

```
src/
├── main/
│   ├── java/com/example/dashboard/
│   │   ├── DashboardApplication.java      # Main Spring Boot application
│   │   ├── controller/
│   │   │   └── DashboardController.java   # MVC controller
│   │   ├── model/
│   │   │   ├── DashboardData.java         # Root data model
│   │   │   ├── ServiceData.java           # Service information
│   │   │   ├── DeploymentData.java        # Deployment details
│   │   │   └── HealthStatus.java          # Health status enum
│   │   ├── service/
│   │   │   └── DashboardService.java      # Business logic & mock data
│   │   └── util/
│   │       ├── TimeFormatter.java         # Relative time formatting
│   │       ├── VersionParser.java         # Semantic version parsing
│   │       └── DriftCalculator.java       # Version drift detection
│   └── resources/
│       ├── application.properties         # Spring configuration
│       ├── templates/
│       │   └── dashboard.html             # Main Thymeleaf template
│       └── static/css/
│           └── dashboard.css              # Custom styles
└── test/
    └── java/com/example/dashboard/        # Test classes
```

## Architecture

This is a **server-side rendered application** using Spring Boot MVC with Thymeleaf templates. All data is currently mocked for demonstration purposes, but the architecture is designed to easily swap in real API calls.

### Key Components

- **DashboardService**: Provides mock deployment data for all services
- **DashboardController**: Handles HTTP requests and prepares view models
- **Thymeleaf Templates**: Server-side HTML rendering with Bootstrap styling
- **Utility Classes**: Time formatting, version parsing, and drift calculation

## Health Status Indicators

| Status   | Color  | Meaning |
|----------|--------|---------|
| Healthy  | Green  | All health checks passing |
| Degraded | Yellow | Partial functionality, elevated errors |
| Down     | Red    | Service unavailable |

## Version Drift Detection

The dashboard automatically detects when environments fall behind:

- **Staging Warning**: Development is more than 2 minor versions ahead
- **Production Warning**: Staging is more than 1 minor version ahead

## Demo Services

The dashboard displays these mock services:

1. **API Gateway** - Main API routing
2. **Auth Service** - Authentication/authorization
3. **User Service** - User management
4. **Payment Service** - Payment processing
5. **Notification Service** - Email/SMS notifications
6. **Search Service** - Search functionality

## Future Enhancements

- Real API integration (currently uses mock data)
- Historical deployment data and trends
- Deployment triggering from dashboard
- Notification/alerting system
- Multi-team views
- Dark mode support

## Product Documentation

See the `/product-docs` directory for detailed specifications:

- `PRD.md` - Product Requirements Document
- `TECHNICAL_SPEC.md` - Technical architecture and design
- `DATA_MODEL.md` - Data structures and mock data

## License

This is a demonstration project built for educational purposes.
