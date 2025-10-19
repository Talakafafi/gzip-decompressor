# ===== Stage 1: Build the application =====
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

# Copy pom.xml and download dependencies (for caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the source code
COPY src ./src

# Build the JAR (skip tests for faster build)
RUN mvn clean package -DskipTests

# ===== Stage 2: Run the application =====
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy built jar from builder stage
COPY --from=builder /app/target/*.jar app.jar

# Expose port (for local clarity; platform overrides this)
EXPOSE 8085

# Use platform-provided port if available, else fallback to 8085
ENV PORT=8085
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT}"]
