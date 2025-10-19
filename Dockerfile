# Build stage
FROM eclipse-temurin:17-jdk-jammy as builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

ENV PORT=8085
EXPOSE 8085
ENTRYPOINT ["java","-jar","app.jar"]
