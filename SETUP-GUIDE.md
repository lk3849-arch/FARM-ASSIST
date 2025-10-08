# Farm Assist - Installation and Setup Guide

## Prerequisites Installation

### 1. Install Java Development Kit (JDK 17+)
Download and install from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
Or use OpenJDK: https://adoptium.net/

### 2. Install Apache Maven
Download from: https://maven.apache.org/download.cgi
- Extract to a folder (e.g., C:\apache-maven-3.9.4)
- Add to system PATH: C:\apache-maven-3.9.4\bin
- Verify: Open new command prompt and run `mvn --version`

### 3. Install Node.js and npm
Download from: https://nodejs.org/en/download/
- Download the Windows Installer (.msi)
- Run the installer (includes npm)
- Verify: Open new command prompt and run `node --version` and `npm --version`

## Quick Setup Steps

### Option 1: Using Batch Scripts (Recommended)
1. Open Command Prompt as Administrator
2. Navigate to the project folder:
   ```
   cd "C:\Users\lalit\OneDrive\Desktop\project1"
   ```
3. Run the installation script:
   ```
   install-dependencies.bat
   ```
4. After installation completes, start the application:
   ```
   start-app.bat
   ```

### Option 2: Manual Setup

#### Backend Setup
1. Open Command Prompt and navigate to backend folder:
   ```
   cd "C:\Users\lalit\OneDrive\Desktop\project1\farm-assist-backend"
   ```
2. Install dependencies and compile:
   ```
   mvn clean install
   ```
3. Run the application:
   ```
   mvn spring-boot:run
   ```
   Backend will be available at: http://localhost:8080

#### Frontend Setup
1. Open another Command Prompt and navigate to frontend folder:
   ```
   cd "C:\Users\lalit\OneDrive\Desktop\project1\farm-assist-frontend"
   ```
2. Install dependencies:
   ```
   npm install
   ```
3. Start the development server:
   ```
   npm start
   ```
   Frontend will be available at: http://localhost:3000

## Application URLs

- **Frontend Application**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **API Documentation (Swagger)**: http://localhost:8080/swagger-ui.html
- **H2 Database Console**: http://localhost:8080/h2-console
  - JDBC URL: jdbc:h2:mem:farmassist
  - Username: sa
  - Password: password

## Troubleshooting

### Common Issues

1. **Java not found**:
   - Ensure JDK 17+ is installed and JAVA_HOME is set
   - Add Java to system PATH

2. **Maven not found**:
   - Download and install Maven
   - Add Maven bin directory to system PATH

3. **Node.js/npm not found**:
   - Download and install Node.js from nodejs.org
   - Restart command prompt after installation

4. **Port already in use**:
   - Backend (8080): Stop any other applications using port 8080
   - Frontend (3000): Stop any other React applications

5. **CORS Issues**:
   - Ensure backend is running before starting frontend
   - Check that proxy is configured in frontend package.json

### Verification Steps

1. **Check Java Installation**:
   ```
   java --version
   javac --version
   ```

2. **Check Maven Installation**:
   ```
   mvn --version
   ```

3. **Check Node.js Installation**:
   ```
   node --version
   npm --version
   ```

4. **Test Backend**:
   - Visit: http://localhost:8080/api/climate/data
   - Should return JSON data

5. **Test Frontend**:
   - Visit: http://localhost:3000
   - Should show Farm Assist homepage

## Default Sample Data

The application comes pre-loaded with:
- 6 crop varieties (Rice, Wheat, Corn, Tomato, Cotton, Sugarcane)
- Climate data for 6 Indian cities
- 2 sample farmers
- Historical climate records for different seasons

## First Steps After Setup

1. **Visit the Dashboard**: http://localhost:3000/dashboard
2. **Add Climate Data**: Go to Climate Data page and add new records
3. **Perform Soil Analysis**: Go to Soil Analysis page and input soil parameters
4. **Get Crop Recommendations**: Use the Crop Recommendations page

## Development Mode

Both applications support hot reloading:
- **Backend**: Changes to Java files require restart
- **Frontend**: Changes to React files auto-reload in browser

## Production Deployment

### Backend
```bash
mvn clean package
java -jar target/farm-assist-backend-1.0.0.jar
```

### Frontend
```bash
npm run build
# Serve the build folder with a web server
```

## Support

If you encounter any issues:
1. Check the console output for error messages
2. Verify all prerequisites are installed correctly
3. Ensure ports 3000 and 8080 are available
4. Check the application logs for detailed error information

## Project Features

✅ **Climate Data Management**
✅ **Soil Analysis with Fertility Scoring**
✅ **AI-Powered Crop Recommendations**
✅ **Interactive Dashboard with Charts**
✅ **Historical Data Analysis**
✅ **REST API with Swagger Documentation**
✅ **Responsive Web Interface**
✅ **Real-time Data Visualization**

The application is ready for production use and can be extended with additional features as needed.
