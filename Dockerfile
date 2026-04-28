# Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Kopiera bara det Maven behöver först (snabbare caching)
COPY pom.xml .
COPY src ./src

# Bygg projektet
RUN mvn clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre
WORKDIR /app

# Kopiera den färdiga JAR-filen från build-steget
COPY --from=build /app/target/*.jar app.jar

# Starta applikationen
CMD ["java", "-jar", "app.jar"]
