# Use a maintained JDK 17 image
FROM eclipse-temurin:17-jdk-jammy

# Install Maven
RUN apt-get update && apt-get install -y maven

# Set working directory
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Build the project
RUN mvn clean package -DskipTests

# Expose the application port
EXPOSE 8080

# Run the Spring Boot app
CMD ["java", "-jar", "target/JwtSecurityProject-0.0.1-SNAPSHOT.jar"]
