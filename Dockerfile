# ====== Stage 1: build con Maven (JDK 17) ======
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests clean package

# ====== Stage 2: runtime con Payara Micro (JDK 17) ======
FROM payara/micro:6.2024.6-jdk17
COPY --from=build /app/target/TallerJSF-App.war /opt/payara/deployments/ROOT.war
# Contexto raíz "/"
ENV PAYARA_ARGS="--nocluster --autoBindHttp --deploymentDir /opt/payara/deployments --contextRoot /"
EXPOSE 8080
