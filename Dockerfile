FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy the generated JAR file
COPY target/*.jar app.jar

# Expose application port
EXPOSE 8080

# Run the Java application
ENTRYPOINT ["java", "-jar", "app.jar"]
