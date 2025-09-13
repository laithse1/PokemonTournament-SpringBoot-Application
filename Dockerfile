# Use an OpenJDK image as the base
FROM openjdk:22-slim

# Set the working directory in the container
WORKDIR /app

# Copy the jar file (replace with your actual jar name if different)
COPY target/*.jar /app/app.jar

COPY /data /app/data

# Expose the port your app runs on (adjust if different)
EXPOSE 8081

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
