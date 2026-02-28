# Dogs Web API

A comprehensive Spring Boot REST API for managing dog breeds and individual dogs with full CRUD operations, following SOLID principles and clean architecture patterns.

## 🚀 Quick Access

**Start the application and visit**: `http://localhost:8080/dogs-api/`

🎨 **Interactive Web Interface** - No setup required!
📊 **Live API Dashboard** - Real-time statistics
🧪 **One-Click Testing** - All endpoints at your fingertips

## Features

- **Complete CRUD Operations**: Create, Read, Update, Delete dogs and breeds
- **RESTful API Design**: Clean, intuitive endpoints following REST conventions
- **Data Persistence**: H2 database for development, easily switchable to PostgreSQL
- **Data Validation**: Comprehensive input validation with meaningful error messages
- **Search Functionality**: Search dogs by name, breed, or sub-breed
- **Automatic Data Initialization**: Populates database with initial dog breed data from `dog.json`
- **Comprehensive Testing**: Unit tests for all layers (Repository, Service, Controller)
- **Exception Handling**: Global exception handling with proper HTTP status codes
- **Cross-Origin Support**: CORS enabled for frontend integration
- **H2 Console**: Built-in database console for development

##  Architecture

This project follows **SOLID principles** and **clean architecture**:

```
┌─────────────────┐
│   Controllers   │ ← REST API Endpoints
├─────────────────┤
│    Services     │ ← Business Logic
├─────────────────┤
│   Repositories  │ ← Data Access Layer
├─────────────────┤
│    Entities     │ ← Database Models
└─────────────────┘
```

### Key Design Patterns

- **Repository Pattern**: Abstracts data access logic
- **DTO Pattern**: Separates API models from domain models
- **Service Layer Pattern**: Encapsulates business logic
- **Dependency Injection**: Loose coupling with Spring DI
- **Exception Handling**: Centralized error management

## 🚀 Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd dogs-web-api
   ```

2. **Build and run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. **Access the API**:
   - **Interactive UI**: `http://localhost:8080/dogs-api/` 🎨
   - **API Base URL**: `http://localhost:8080/dogs-api`
   - **H2 Console**: `http://localhost:8080/dogs-api/h2-console`
     - JDBC URL: `jdbc:h2:mem:dogsdb`
     - Username: `sa`
     - Password: `password`

## 🎨 Interactive Web Interface

The application includes a **beautiful, interactive web interface** for exploring and testing the API without needing external tools like Postman or curl.

### 🖼️ Interface Preview

The web interface provides:
- **📊 Live Dashboard**: Real-time statistics showing total breeds, dogs, and sub-breeds
- **🧪 Interactive Testing**: One-click API testing with formatted responses
- **🎨 Modern Design**: Professional gradient backgrounds and smooth animations
- **📱 Responsive Layout**: Works seamlessly on desktop and mobile devices

### Features
- **📊 Live Statistics**: Real-time counts of breeds, dogs, and sub-breeds
- **🧪 API Testing**: One-click testing of all endpoints
- **📱 Responsive Design**: Works on desktop and mobile devices
- **🎨 Modern UI**: Clean, professional interface with animations
- **📝 Response Display**: Formatted JSON responses with status codes

### How to Use
1. Open `http://localhost:8080/dogs-api/` in your browser
2. **View Statistics**: See real-time data counts on the dashboard
3. **Test Endpoints**: Click "Try It" buttons to test API calls
4. **View Responses**: See formatted JSON responses and HTTP status codes
5. **Interactive Testing**: Create, update, and delete data through the interface

### Available Endpoints in UI

#### 🐕 Dog Management
- **Get All Dogs** - View all dogs in the database
- **Get Dog by ID** - Retrieve specific dog
- **Get Dogs by Breed** - Filter dogs by breed type
- **Search Dogs** - Find dogs by name
- **Create Dog** - Add new dog to the database
- **Update Dog** - Modify existing dog information
- **Delete Dog** - Remove dog from database

#### 🐕‍🦺 Breed Management
- **Get All Breeds** - View all available breeds
- **Get Breed by ID** - Retrieve specific breed
- **Get Breed by Name** - Find breed by name
- **Create Breed** - Add new breed type

### Example Usage
1. **View Data**: The interface automatically loads statistics showing 79 breeds and 121+ dogs
2. **Test API**: Click any "Try It" button to make API calls
3. **See Results**: View formatted JSON responses with HTTP status codes
4. **Create Data**: Use POST endpoints to add new dogs/breeds
5. **Error Handling**: See meaningful error messages for invalid requests

### UI Benefits
- **No Setup Required**: Works immediately after starting the application
- **Educational**: Learn the API structure through interactive exploration
- **Professional**: Suitable for demonstrations and presentations
- **Comprehensive**: All CRUD operations available through the interface

### Running Tests

```bash
mvn test
```

For test coverage report:
```bash
mvn jacoco:report
```

View the report at: `target/site/jacoco/index.html`

##  API Documentation

### Base URL
```
http://localhost:8080/dogs-api
```

### Dog Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dogs` | Get all dogs |
| GET | `/api/dogs/{id}` | Get dog by ID |
| GET | `/api/dogs/breed/{breedName}` | Get dogs by breed |
| GET | `/api/dogs/breed/{breedName}/subbreed/{subBreed}` | Get dogs by breed and sub-breed |
| GET | `/api/dogs/search?name={name}` | Search dogs by name |
| POST | `/api/dogs` | Create new dog |
| PUT | `/api/dogs/{id}` | Update existing dog |
| DELETE | `/api/dogs/{id}` | Delete dog |

### Breed Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/breeds` | Get all breeds |
| GET | `/api/breeds/{id}` | Get breed by ID |
| GET | `/api/breeds/name/{name}` | Get breed by name |
| POST | `/api/breeds` | Create new breed |
| PUT | `/api/breeds/{id}` | Update existing breed |
| DELETE | `/api/breeds/{id}` | Delete breed |

### Request/Response Examples

#### Create a Dog
```bash
POST /api/dogs
Content-Type: application/json

{
  "name": "Buddy",
  "breed": "Labrador",
  "subBreed": "Golden"
}
```

#### Response
```json
{
  "id": 1,
  "name": "Buddy",
  "breed": "Labrador",
  "subBreed": "Golden"
}
```

#### Get All Dogs
```bash
GET /api/dogs
```

#### Response
```json
[
  {
    "id": 1,
    "name": "Buddy",
    "breed": "Labrador",
    "subBreed": "Golden"
  },
  {
    "id": 2,
    "name": "Max",
    "breed": "Poodle",
    "subBreed": "Miniature"
  }
]
```

##  Testing

The project includes comprehensive unit tests for all layers:

### Test Coverage
- **Repository Layer**: Data access methods
- **Service Layer**: Business logic and validation
- **Controller Layer**: REST endpoints and request handling

### Running Tests
```bash
# Run all tests
mvn test

# Run tests with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=BreedServiceTest
```

### Test Technologies Used
- **JUnit 5**: Testing framework
- **Mockito**: Mocking framework
- **Spring Boot Test**: Integration testing support
- **TestContainers**: Database testing (if needed)
- **JaCoCo**: Code coverage

##  Configuration

### Database Configuration

#### Development (H2)
```properties
spring.datasource.url=jdbc:h2:mem:dogsdb
spring.datasource.username=sa
spring.datasource.password=password
```

#### Production (PostgreSQL)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dogsdb
spring.datasource.username=postgres
spring.datasource.password=your-password
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Application Properties

Key configuration options in `application.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/dogs-api

# Database Configuration
spring.datasource.url=jdbc:h2:mem:dogsdb
spring.datasource.username=sa
spring.datasource.password=password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## 🐳 Docker Deployment

### Building the Docker Image
```bash
mvn clean package
docker build -t dogs-web-api .
```

### Running with Docker
```bash
docker run -p 8080:8080 dogs-web-api
```

### Docker Compose
```bash
docker-compose up -d
```

## 📊 Error Handling

The API provides comprehensive error handling with proper HTTP status codes:

| Status Code | Description |
|-------------|-------------|
| 200 | Success |
| 201 | Created |
| 204 | No Content (successful deletion) |
| 400 | Bad Request (validation errors) |
| 404 | Not Found |
| 409 | Conflict (duplicate resource) |
| 500 | Internal Server Error |

### Error Response Format
```json
{
  "timestamp": "2024-01-01T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Dog not found with id: 999"
}
```

## 🔒 Security Considerations

- Input validation on all endpoints
- SQL injection prevention through JPA
- CORS configuration for frontend integration
- Error message sanitization

## 📈 Performance

- Lazy loading for entity relationships
- Efficient database queries with JPA
- Connection pooling with HikariCP
- Minimal memory footprint

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## 📧 Contact

For questions or support, please contact: [personal.nayyar@gmail.com]

---

## 🚀 Deployment Options

### Option 1: Local Development
```bash
mvn spring-boot:run
```

### Option 2: JAR Deployment
```bash
mvn clean package
java -jar target/dogs-web-api-1.0.0.jar
```

### Option 3: Docker Deployment
```bash
docker build -t dogs-web-api .
docker run -p 8080:8080 dogs-web-api
```

### Option 4: Cloud Deployment
The application can be deployed to:
- Heroku
- AWS Elastic Beanstalk
- Google Cloud Platform
- Azure App Service

## 🔍 Monitoring

The application includes Spring Boot Actuator endpoints:

- `/actuator/health` - Application health
- `/actuator/info` - Application information

Access them at: `http://localhost:8080/dogs-api/actuator`

---