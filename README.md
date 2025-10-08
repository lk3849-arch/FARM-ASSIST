# Farm Assist - Smart Farming Solution

A comprehensive farming assistance application built with Java Spring Boot backend (80%) and React frontend (20%) that helps farmers make data-driven decisions about crop selection, soil management, and climate monitoring.

## Features

### 🌱 Core Functionality
- **Climate Data Management**: Track temperature, humidity, rainfall, and soil moisture
- **Soil Analysis**: Analyze soil composition, pH levels, and nutrient content
- **Smart Dashboard**: Comprehensive analytics and insights visualization
- **Historical Data**: Previous year data analysis for better decision making

### 📊 Advanced Analytics
- Fertility score calculation
- Climate compatibility assessment
- Risk assessment for farming operations
- Planting schedule optimization

## Technology Stack

### Backend (Java - 80%)
- **Framework**: Spring Boot 3.1.0
- **Database**: H2 (development), MySQL (production ready)
- **ORM**: JPA/Hibernate
- **Security**: Spring Security
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven

### Frontend (React - 20%)
- **Framework**: React 18.2.0
- **UI Library**: React Bootstrap
- **Charts**: Recharts
- **HTTP Client**: Axios
- **Routing**: React Router Dom
- **Icons**: Font Awesome

## Project Structure

```
farm-assist/
├── farm-assist-backend/        # Java Spring Boot Application
│   ├── src/main/java/com/farmassist/
│   │   ├── controller/         # REST Controllers
│   │   ├── service/           # Business Logic
│   │   ├── repository/        # Data Access Layer
│   │   ├── model/            # Entity Models
│   │   ├── dto/              # Data Transfer Objects
│   │   └── config/           # Configuration Classes
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
└── farm-assist-frontend/       # React Application
    ├── public/
    ├── src/
    │   ├── components/        # Reusable Components
    │   ├── pages/            # Page Components
    │   └── App.js
    └── package.json
```

## Getting Started

### Prerequisites
- Java 17+
- Node.js 16+
- Maven 3.6+
- npm or yarn

### Backend Setup

1. Navigate to the backend directory:
```bash
cd farm-assist-backend
```

2. Install dependencies and run:
```bash
mvn clean install
mvn spring-boot:run
```

The backend server will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd farm-assist-frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:3000`

## API Endpoints

### Climate Data
- `GET /api/climate/data` - Get all climate data
- `POST /api/climate/data` - Add new climate data
- `GET /api/climate/data/location/{location}` - Get data by location
- `GET /api/climate/current/{location}` - Get current weather

### Soil Analysis
- `GET /api/soil/analysis` - Get all soil analyses
- `POST /api/soil/analysis` - Create new analysis
- `GET /api/soil/analysis/farmer/{farmerId}` - Get farmer's analyses
- `GET /api/soil/analysis/farmer/{farmerId}/latest` - Get latest analysis

### Farmer Management
- `GET /api/farmers` - Get all farmers
- `POST /api/farmers/register` - Register new farmer
- `GET /api/farmers/{id}` - Get farmer by ID
- `PUT /api/farmers/{id}` - Update farmer information

## Database Schema

### Key Entities
- **ClimateData**: Weather and environmental conditions
- **Crop**: Crop varieties with growing requirements
- **SoilAnalysis**: Soil composition and fertility data
- **Farmer**: User information and farm details
- **FarmingSchedule**: Planting and harvesting schedules

## Features in Detail

### Climate Monitoring
- Real-time weather data integration
- Historical climate data analysis
- Seasonal pattern recognition
- Location-based climate tracking

### Soil Analysis
- Comprehensive soil health assessment
- pH level monitoring
- Nutrient content analysis (N-P-K)
- Organic matter measurement
- Fertility score calculation
- Personalized improvement recommendations

### Smart Dashboard
- Real-time data visualization
- Interactive charts and graphs
- Performance metrics
- Trend analysis
- Quick insights and alerts

## Configuration

### Database Configuration
The application uses H2 in-memory database by default. To use MySQL:

1. Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/farmassist
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

2. Add MySQL dependency to `pom.xml` (already included)

### Weather API Integration
To enable real weather data:

1. Get API key from OpenWeatherMap
2. Update `application.properties`:
```properties
weather.api.key=your_api_key
weather.api.url=https://api.openweathermap.org/data/2.5/weather
```

## Testing

### Backend Testing
```bash
cd farm-assist-backend
mvn test
```

### Frontend Testing
```bash
cd farm-assist-frontend
npm test
```

## Production Deployment

### Backend Deployment
1. Build the application:
```bash
mvn clean package
```

2. Run the JAR file:
```bash
java -jar target/farm-assist-backend-1.0.0.jar
```

### Frontend Deployment
1. Build the application:
```bash
npm run build
```

2. Serve the build files using a web server (nginx, Apache, etc.)

## API Documentation

Once the backend is running, visit:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- API Docs: `http://localhost:8080/api-docs`

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## Sample Data

The application comes with pre-loaded sample data including:
- 6 crop varieties (Rice, Wheat, Corn, Tomato, Cotton, Sugarcane)
- Climate data for major Indian cities
- Sample farmers and soil analyses

## Future Enhancements

- Mobile application (React Native)
- IoT sensor integration
- Advanced analytics and reporting
- Satellite imagery integration
- Multi-language support
- Weather prediction models
- Pest and disease detection
- Market price predictions
- Crop recommendation system

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support and questions:
- Email: support@farmassist.com
- Documentation: [Wiki](https://github.com/farmassist/wiki)
- Issues: [GitHub Issues](https://github.com/farmassist/issues)

## Acknowledgments

- OpenWeatherMap for weather data API
- Spring Boot team for the excellent framework
- React community for the frontend ecosystem
- All farmers who inspire this work

---

**Farm Assist** - Empowering farmers with technology for sustainable agriculture 🌱
