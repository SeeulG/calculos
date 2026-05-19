# ── Etapa 1: compilar el JAR ──────────────────────────────────────
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiar pom y descargar dependencias primero (caché de capas)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar el código fuente y compilar
COPY src ./src
RUN mvn clean package -DskipTests

# ── Etapa 2: imagen final ligera ──────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiar el JAR generado
COPY --from=build /app/target/*.jar app.jar

# Render usa la variable de entorno PORT (por defecto 10000)
ENV PORT=10000
EXPOSE 10000

ENTRYPOINT ["java", "-jar", "-Dserver.port=${PORT}", "app.jar"]