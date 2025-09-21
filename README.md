# FitTrack - Fitness Recommendation and Tracking Platform

A comprehensive fitness and nutrition tracking application built with Spring Boot backend and React frontend, featuring a rule-based recommendation engine for personalized fitness and nutrition plans.

## 🏗️ Architecture

### Tech Stack
- **Backend**: Java 17, Spring Boot 3.2, Spring Security, Spring Data JPA
- **Database**: Oracle Database 21c XE
- **Frontend**: React 18, Vite, Axios, React Router, Recharts
- **Authentication**: JWT (JSON Web Tokens)
- **Containerization**: Docker, Docker Compose
- **Orchestration**: Kubernetes (optional)
- **Cloud**: AWS (ECS, RDS, CloudFormation)

### Microservices Architecture
- **UserService**: User profile management, authentication, and authorization
- **RecommendationService**: Rule-based engine for personalized recommendations
- **WorkoutService**: Workout planning, scheduling, and progress tracking
- **MealService**: Meal tracking with detailed nutritional information

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Node.js 18 or higher
- Docker and Docker Compose
- Oracle Database 21c XE (or use Docker)

### Local Development Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd FitTrack
   ```

2. **Start the database and services with Docker Compose**
   ```bash
   docker-compose up -d
   ```

3. **Backend Setup**
   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```

4. **Frontend Setup**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

5. **Access the application**
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080/api
   - Database: localhost:1521 (system/your_password)

## 📱 Features

### User Management
- User registration and authentication
- Profile management with fitness goals and dietary preferences
- Secure password management

### Workout Planning
- Create and schedule workouts
- Track different workout types (cardio, strength, flexibility, sports)
- Monitor workout completion and progress
- Calculate calories burned

### Meal Tracking
- Log meals with detailed nutritional information
- Track macronutrients (protein, carbs, fats)
- Monitor daily calorie intake
- Support for different meal types (breakfast, lunch, dinner, snacks)

### Progress Reports
- Visual charts and graphs for workout and nutrition progress
- Weekly, monthly, and yearly progress tracking
- Calorie balance analysis
- Macro distribution visualization

### Smart Recommendations
- Rule-based recommendation engine
- Personalized workout suggestions based on fitness goals
- Nutrition recommendations based on dietary preferences
- Activity level-based recommendations

## 🐳 Docker Deployment

### Using Docker Compose
```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

### Individual Container Builds
```bash
# Backend
cd backend
docker build -t fittrack-backend .
docker run -p 8080:8080 fittrack-backend

# Frontend
cd frontend
docker build -t fittrack-frontend .
docker run -p 3000:80 fittrack-frontend
```

## ☸️ Kubernetes Deployment

### Prerequisites
- Kubernetes cluster
- kubectl configured
- Ingress controller (nginx recommended)

### Deploy to Kubernetes
```bash
# Create namespace
kubectl apply -f k8s/namespace.yaml

# Deploy services
kubectl apply -f k8s/backend-deployment.yaml
kubectl apply -f k8s/backend-service.yaml
kubectl apply -f k8s/frontend-deployment.yaml
kubectl apply -f k8s/frontend-service.yaml

# Deploy ingress
kubectl apply -f k8s/ingress.yaml

# Deploy HPA for auto-scaling
kubectl apply -f k8s/hpa.yaml
```

### Access the application
- Add `fittrack.local` to your hosts file pointing to your ingress IP
- Access at: http://fittrack.local

## ☁️ AWS Deployment

### Prerequisites
- AWS CLI configured
- Docker installed
- Appropriate AWS permissions

### Deploy to AWS
```bash
cd aws
./deploy.sh dev us-east-1
```

### Manual AWS Setup
1. Create ECR repositories
2. Build and push Docker images
3. Deploy CloudFormation stack
4. Configure secrets in AWS Secrets Manager

## 🔧 Configuration

### Backend Configuration
Update `backend/src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=fittrack_user
spring.datasource.password=your_password

# JWT Configuration
jwt.secret=mySecretKey
jwt.expiration=86400000
```

### Frontend Configuration
Update `frontend/vite.config.js` for API proxy settings:

```javascript
export default defineConfig({
  server: {
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      }
    }
  }
})
```

## 📊 API Documentation

### Authentication Endpoints
- `POST /api/auth/signup` - User registration
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup/{userId}/password` - Set password

### User Endpoints
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile
- `POST /api/users/change-password` - Change password

### Workout Endpoints
- `GET /api/workouts` - Get user workouts
- `POST /api/workouts` - Create workout
- `PUT /api/workouts/{id}` - Update workout
- `DELETE /api/workouts/{id}` - Delete workout
- `POST /api/workouts/{id}/complete` - Complete workout

### Meal Endpoints
- `GET /api/meals` - Get user meals
- `POST /api/meals` - Create meal
- `PUT /api/meals/{id}` - Update meal
- `DELETE /api/meals/{id}` - Delete meal

### Recommendation Endpoints
- `POST /api/recommendations/generate` - Generate recommendations
- `GET /api/recommendations` - Get user recommendations
- `GET /api/recommendations/active` - Get active recommendations

## 🧪 Testing

### Backend Tests
```bash
cd backend
./mvnw test
```

### Frontend Tests
```bash
cd frontend
npm test
```

### Integration Tests
```bash
# Start services
docker-compose up -d

# Run integration tests
./mvnw verify -P integration-tests
```

## 📈 Monitoring and Logging

### Health Checks
- Backend: `GET /api/actuator/health`
- Frontend: `GET /`

### Logging
- Backend: Logback with structured logging
- Frontend: Console logging with error boundaries
- Docker: Container logs via `docker-compose logs`

### Metrics
- Spring Boot Actuator metrics
- Custom business metrics
- Database connection pool metrics

## 🔒 Security

### Authentication
- JWT-based authentication
- Password hashing with BCrypt
- Session management

### Authorization
- Role-based access control
- Method-level security
- CORS configuration

### Data Protection
- Input validation
- SQL injection prevention
- XSS protection

## 🚀 Performance Optimization

### Backend
- Connection pooling
- Lazy loading for JPA entities
- Caching strategies
- Async processing

### Frontend
- Code splitting
- Lazy loading
- Image optimization
- Bundle optimization

### Database
- Indexing strategies
- Query optimization
- Connection pooling

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Check the documentation
- Review the API documentation

## 🔄 Roadmap

- [ ] Mobile app (React Native)
- [ ] Social features and challenges
- [ ] Integration with fitness wearables
- [ ] Advanced analytics and AI recommendations
- [ ] Multi-language support
- [ ] Offline support
- [ ] Push notifications

