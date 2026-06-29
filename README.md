# Hello GitHub - Spring Boot REST API

A simple Spring Boot 3.3.0 application with a REST API endpoint that returns "Hello GitHub".

## Requirements

- **Java**: 17 or higher
- **Maven**: 3.6.0 or higher (or **Gradle**: 7.0+)
- **Spring Boot**: 3.3.0

## Project Structure

```
hello-github/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── Application.java
│   │   │       └── controller/
│   │   │           └── HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/example/
│               └── controller/
│                   └── HelloControllerTest.java
├── pom.xml
├── build.gradle
└── README.md
```

## API Endpoints

### GET /hello

Returns a plain text greeting message.

**Request:**
```bash
curl -X GET http://localhost:8080/hello
```

**Response:**
```
Hello GitHub
```

**Response Details:**
- Status Code: `200 OK`
- Content-Type: `text/plain`
- Body: `Hello GitHub`

## Build and Run

### Prerequisites

#### For Maven:
```bash
mvn --version
```

#### For Gradle:
```bash
gradle --version
```

### Build the Application

Navigate to the project directory and run:

#### Using Maven:
```bash
mvn clean install
```

This command will:
- Clean any previous builds
- Compile the source code
- Run unit tests
- Package the application as a JAR file

The JAR file will be located at `target/hello-github-1.0.0.jar`

#### Using Gradle:
```bash
gradle clean build
```

This command will:
- Clean any previous builds
- Compile the source code
- Run unit tests
- Package the application as a JAR file

The JAR file will be located at `build/libs/hello-github-1.0.0.jar`

### Run the Application

#### Option 1: Using Maven
```bash
mvn spring-boot:run
```

#### Option 2: Using Gradle
```bash
gradle bootRun
```

#### Option 3: Using the JAR file (built with Maven)
```bash
java -jar target/hello-github-1.0.0.jar
```

#### Option 4: Using the JAR file (built with Gradle)
```bash
java -jar build/libs/hello-github-1.0.0.jar
```

The application will start and listen on `http://localhost:8080`

### Verify the Application

Once the application is running, test the endpoint:

```bash
curl http://localhost:8080/hello
```

Expected output:
```
Hello GitHub
```

## Configuration

Application settings can be modified in `src/main/resources/application.properties`:

```properties
spring.application.name=hello-github-api
server.port=8080
logging.level.root=INFO
logging.level.com.example=DEBUG
```

To use a different port, modify the `server.port` property before running the application.

## Testing

#### Using Maven:
```bash
mvn test
```

#### Using Gradle:
```bash
gradle test
```

Tests verify that:
- The `/hello` endpoint responds with status `200 OK`
- The response content type is `text/plain`
- The response body is `Hello GitHub`

## Technologies Used

- **Java**: 17
- **Spring Boot**: 3.3.0
- **Maven**: 3.6.0+ (or **Gradle**: 7.0+)
- **Spring Web**: REST API support
- **JUnit 5**: Testing framework
- **Spring Boot Test**: Integration testing

## Development

For local development, the `spring-boot-devtools` dependency enables automatic restart on code changes.

## Troubleshooting

### Port Already in Use

If port 8080 is already in use, modify `application.properties`:

```properties
server.port=8081
```

### Java Version Mismatch

Ensure your system is using Java 17:

```bash
java -version
```

## License

MIT