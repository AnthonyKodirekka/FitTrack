# FitTrack Backend

Spring Boot backend application for the FitTrack fitness tracking platform.

## 🏗️ Architecture

- **Framework**: Spring Boot 3.2
- **Java Version**: 17
- **Database**: Oracle Database 21c XE
- **Security**: Spring Security with JWT
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Oracle Database 21c XE

### Local Development

1. **Start Oracle Database**
   ```bash
   # Using Docker
   docker run -d --name oracle-db \
     -e ORACLE_PWD=your_password \
     -p 1521:1521 \
     -p 5500:5500 \
     container-registry.oracle.com/database/express:21.3.0-xe
   ```

2. **Configure Database**
   ```sql
   -- Connect as system user
   CREATE USER fittrack_user IDENTIFIED BY your_password;
   GRANT CONNECT, RESOURCE TO fittrack_user;
   GRANT CREATE SESSION TO fittrack_user;
   GRANT UNLIMITED TABLESPACE TO fittrack_user;
   ```

3. **Update Configuration**
   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
   spring.datasource.username=fittrack_user
   spring.datasource.password=your_password
   ```

4. **Run the Application**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Access the Application**
   - API Base URL: http://localhost:8080/api
   - Health Check: http://localhost:8080/api/actuator/health
   - Swagger UI: http://localhost:8080/api/swagger-ui.html

## 📦 Project Structure

```
src/
├── main/
│   ├── java/com/fittrack/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # Data repositories
│   │   ├── security/       # Security configuration
│   │   ├── service/        # Business logic services
│   │   └── FitTrackApplication.java
│   └── resources/
│       └── application.properties
└── test/                   # Test classes
```

## 🔧 Configuration

### Database Configuration
```properties
# Oracle Database
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=fittrack_user
spring.datasource.password=your_password
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.Oracle12cDialect
```

### Security Configuration
```properties
# JWT Configuration
jwt.secret=mySecretKey
jwt.expiration=86400000

# CORS Configuration
spring.web.cors.allowed-origins=http://localhost:3000
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
spring.web.cors.allowed-headers=*
```

## 🏛️ API Endpoints

### Authentication
- `POST /api/auth/signup` - User registration
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup/{userId}/password` - Set password

### Users
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile
- `POST /api/users/change-password` - Change password

### Workouts
- `GET /api/workouts` - Get user workouts
- `POST /api/workouts` - Create workout
- `GET /api/workouts/{id}` - Get workout by ID
- `PUT /api/workouts/{id}` - Update workout
- `DELETE /api/workouts/{id}` - Delete workout
- `POST /api/workouts/{id}/complete` - Complete workout
- `GET /api/workouts/status/{status}` - Get workouts by status
- `GET /api/workouts/upcoming` - Get upcoming workouts
- `GET /api/workouts/completed` - Get completed workouts
- `GET /api/workouts/stats/calories` - Get calories burned stats

### Meals
- `GET /api/meals` - Get user meals
- `POST /api/meals` - Create meal
- `GET /api/meals/{id}` - Get meal by ID
- `PUT /api/meals/{id}` - Update meal
- `DELETE /api/meals/{id}` - Delete meal
- `GET /api/meals/type/{mealType}` - Get meals by type
- `GET /api/meals/date` - Get meals by date
- `GET /api/meals/range` - Get meals by date range
- `GET /api/meals/stats/calories` - Get calories consumed stats
- `GET /api/meals/stats/macros` - Get macro nutrients stats

### Recommendations
- `POST /api/recommendations/generate` - Generate recommendations
- `GET /api/recommendations` - Get user recommendations
- `GET /api/recommendations/active` - Get active recommendations
- `GET /api/recommendations/type/{type}` - Get recommendations by type
- `PUT /api/recommendations/{id}/status` - Update recommendation status
- `DELETE /api/recommendations/{id}` - Delete recommendation

## 🧪 Testing

### Unit Tests
```bash
./mvnw test
```

### Integration Tests
```bash
./mvnw verify -P integration-tests
```

### Test Coverage
```bash
./mvnw jacoco:report
```

## 🐳 Docker

### Build Image
```bash
docker build -t fittrack-backend .
```

### Run Container
```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:oracle:thin:@host.docker.internal:1521:xe \
  -e SPRING_DATASOURCE_USERNAME=fittrack_user \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  fittrack-backend
```

## 📊 Monitoring

### Health Checks
- Health endpoint: `/api/actuator/health`
- Info endpoint: `/api/actuator/info`
- Metrics endpoint: `/api/actuator/metrics`

### Logging
- Logback configuration
- Structured logging with JSON format
- Log levels configurable via environment variables

## 🔒 Security Features

### Authentication
- JWT-based authentication
- Password hashing with BCrypt
- Session management

### Authorization
- Role-based access control
- Method-level security annotations
- CORS configuration

### Data Protection
- Input validation with Bean Validation
- SQL injection prevention
- XSS protection

## 🚀 Performance

### Database Optimization
- Connection pooling with HikariCP
- Lazy loading for JPA entities
- Query optimization

### Caching
- Spring Cache abstraction
- Redis integration (optional)
- HTTP response caching

### Monitoring
- Micrometer metrics
- Custom business metrics
- Database connection pool metrics

## 🔧 Development

### Code Style
- Google Java Style Guide
- SpotBugs for static analysis
- Checkstyle for code formatting

### Git Hooks
- Pre-commit hooks for code quality
- Automated testing on push
- Code coverage requirements

## 📚 Dependencies

### Core Dependencies
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- Spring Boot Starter Validation
- Spring Boot Starter Actuator

### Database
- Oracle JDBC Driver
- Hibernate ORM

### Security
- JWT (jjwt)
- BCrypt

### Testing
- Spring Boot Starter Test
- JUnit 5
- Mockito
- TestContainers

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Issues**
   - Check Oracle database is running
   - Verify connection string and credentials
   - Ensure database user has proper permissions

2. **JWT Token Issues**
   - Check JWT secret configuration
   - Verify token expiration settings
   - Ensure proper token format in requests

3. **CORS Issues**
   - Check CORS configuration
   - Verify allowed origins
   - Ensure proper headers in requests

### Debug Mode
```bash
./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Ddebug=true"
```

## 📈 Scaling

### Horizontal Scaling
- Stateless application design
- Load balancer ready
- Database connection pooling

### Vertical Scaling
- JVM tuning options
- Memory optimization
- CPU utilization monitoring

## 🔄 CI/CD

### GitHub Actions
- Automated testing
- Code quality checks
- Docker image building
- Deployment automation

### Docker Registry
- Automated image pushing
- Version tagging
- Security scanning

