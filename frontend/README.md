# FitTrack Frontend

React-based frontend application for the FitTrack fitness tracking platform.

## 🏗️ Architecture

- **Framework**: React 18
- **Build Tool**: Vite
- **Routing**: React Router v6
- **HTTP Client**: Axios
- **Charts**: Recharts
- **Icons**: Lucide React
- **Styling**: CSS3 with utility classes

## 🚀 Quick Start

### Prerequisites
- Node.js 18 or higher
- npm or yarn

### Local Development

1. **Install Dependencies**
   ```bash
   npm install
   ```

2. **Start Development Server**
   ```bash
   npm run dev
   ```

3. **Access the Application**
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080/api (proxied)

## 📦 Project Structure

```
src/
├── components/
│   ├── auth/           # Authentication components
│   │   ├── Login.jsx
│   │   └── Register.jsx
│   ├── Dashboard.jsx   # Main dashboard
│   ├── Layout.jsx      # Application layout
│   ├── MealTracker.jsx # Meal tracking component
│   ├── ProgressReports.jsx # Progress reports
│   ├── Profile.jsx     # User profile
│   └── WorkoutPlanner.jsx # Workout planning
├── contexts/
│   └── AuthContext.jsx # Authentication context
├── App.jsx            # Main application component
├── App.css           # Global styles
├── main.jsx          # Application entry point
└── index.css         # Base styles
```

## 🔧 Configuration

### Vite Configuration
```javascript
// vite.config.js
export default defineConfig({
  plugins: [react()],
  server: {
    port: 3000,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false,
      }
    }
  }
})
```

### Environment Variables
Create `.env.local` file:
```env
VITE_API_BASE_URL=http://localhost:8080/api
VITE_APP_NAME=FitTrack
```

## 🎨 UI Components

### Layout Components
- **Layout**: Main application layout with sidebar navigation
- **Header**: Application header with user info
- **Sidebar**: Navigation sidebar with menu items

### Authentication Components
- **Login**: User login form with validation
- **Register**: User registration form with multi-step process

### Feature Components
- **Dashboard**: Overview with stats, charts, and recent activities
- **WorkoutPlanner**: Workout creation, editing, and management
- **MealTracker**: Meal logging with nutritional information
- **ProgressReports**: Visual progress tracking with charts
- **Profile**: User profile management and settings

## 🎯 Features

### Dashboard
- User statistics overview
- Recent workouts and meals
- Active recommendations
- Progress charts and graphs
- Quick action buttons

### Workout Planning
- Create and schedule workouts
- Track different workout types
- Monitor workout completion
- View workout history
- Calculate calories burned

### Meal Tracking
- Log meals with nutritional data
- Track macronutrients
- Monitor daily calorie intake
- View meal history
- Support for different meal types

### Progress Reports
- Visual progress tracking
- Weekly, monthly, yearly views
- Calorie balance analysis
- Macro distribution charts
- Workout frequency tracking

### User Profile
- Personal information management
- Fitness goals and preferences
- Password management
- Account settings

## 🎨 Styling

### CSS Architecture
- Utility-first CSS approach
- Responsive design with mobile-first approach
- Consistent color scheme and typography
- Component-based styling

### Design System
- Color palette with primary, secondary, and neutral colors
- Typography scale with consistent font sizes
- Spacing system with consistent margins and padding
- Component variants and states

### Responsive Design
- Mobile-first approach
- Breakpoints for tablet and desktop
- Flexible grid system
- Responsive navigation

## 🔌 API Integration

### Axios Configuration
```javascript
// Configure axios defaults
axios.defaults.baseURL = '/api';
axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
```

### API Services
- Authentication service
- User service
- Workout service
- Meal service
- Recommendation service

### Error Handling
- Global error boundary
- API error handling
- User-friendly error messages
- Retry mechanisms

## 🧪 Testing

### Unit Tests
```bash
npm test
```

### Component Testing
```bash
npm run test:components
```

### E2E Testing
```bash
npm run test:e2e
```

### Test Coverage
```bash
npm run test:coverage
```

## 🐳 Docker

### Build Image
```bash
docker build -t fittrack-frontend .
```

### Run Container
```bash
docker run -p 3000:80 fittrack-frontend
```

### Docker Compose
```bash
docker-compose up frontend
```

## 📊 Performance

### Optimization Techniques
- Code splitting with React.lazy
- Image optimization
- Bundle analysis
- Lazy loading
- Memoization with React.memo

### Bundle Analysis
```bash
npm run build
npm run analyze
```

### Performance Monitoring
- Web Vitals tracking
- Bundle size monitoring
- Runtime performance metrics

## 🔒 Security

### Authentication
- JWT token management
- Secure token storage
- Automatic token refresh
- Logout functionality

### Data Protection
- Input validation
- XSS prevention
- CSRF protection
- Secure API communication

## 🚀 Deployment

### Production Build
```bash
npm run build
```

### Static Hosting
- Deploy to AWS S3 + CloudFront
- Deploy to Netlify
- Deploy to Vercel

### Docker Deployment
- Multi-stage Docker build
- Nginx for serving static files
- Environment-specific configurations

## 🔧 Development

### Code Quality
- ESLint for code linting
- Prettier for code formatting
- Husky for git hooks
- Pre-commit checks

### Development Tools
- React Developer Tools
- Redux DevTools (if using Redux)
- Vite DevTools
- Browser debugging tools

## 📱 Mobile Support

### Responsive Design
- Mobile-first approach
- Touch-friendly interfaces
- Optimized for small screens
- Progressive Web App features

### Mobile Features
- Touch gestures
- Mobile navigation
- Optimized forms
- Mobile-specific layouts

## 🌐 Internationalization

### Multi-language Support
- React-i18next integration
- Language switching
- RTL support
- Localized content

### Supported Languages
- English (default)
- Spanish
- French
- German

## 🔄 State Management

### Context API
- Authentication context
- User context
- Theme context
- Global state management

### Local State
- Component-level state
- Form state management
- UI state management
- Data caching

## 📈 Analytics

### User Analytics
- Page view tracking
- User interaction tracking
- Performance metrics
- Error tracking

### Business Metrics
- Feature usage tracking
- User engagement metrics
- Conversion tracking
- A/B testing support

## 🐛 Troubleshooting

### Common Issues

1. **API Connection Issues**
   - Check backend server is running
   - Verify API base URL configuration
   - Check network connectivity

2. **Authentication Issues**
   - Verify JWT token validity
   - Check token storage
   - Ensure proper token format

3. **Build Issues**
   - Check Node.js version
   - Clear node_modules and reinstall
   - Check for dependency conflicts

### Debug Mode
```bash
npm run dev -- --debug
```

## 📚 Dependencies

### Core Dependencies
- React 18
- React Router v6
- Axios
- Vite

### UI Dependencies
- Recharts
- Lucide React
- CSS3

### Development Dependencies
- ESLint
- Prettier
- Husky
- Jest
- Testing Library

## 🔄 CI/CD

### GitHub Actions
- Automated testing
- Code quality checks
- Build automation
- Deployment automation

### Build Pipeline
- Dependency installation
- Code linting and formatting
- Unit and integration tests
- Build and deployment

## 📖 Documentation

### Component Documentation
- Storybook integration
- Component examples
- API documentation
- Usage guidelines

### Code Documentation
- JSDoc comments
- README files
- Architecture documentation
- API documentation