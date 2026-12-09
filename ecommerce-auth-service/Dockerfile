# Use official OpenJDK Java 17 runtime as base image
FROM eclipse-temurin:17-jre-alpine

# Set working directory inside container
WORKDIR /app

# Copy the built jar file from target folder into container
COPY target/*.jar app.jar

# Expose the port on which your security/auth service runs (e.g., 8085 or your specific port)
EXPOSE 8085

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]