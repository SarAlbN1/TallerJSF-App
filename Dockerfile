# ====== Stage 1: build con Maven ======
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests clean package

# ====== Stage 2: runtime con Payara Micro ======
FROM payara/micro:latest
# desplegar como ROOT => http://localhost:8080/index.xhtml
COPY --from=build /app/target/TallerJSF-App.war /opt/payara/deployments/ROOT.war
EXPOSE 8080
