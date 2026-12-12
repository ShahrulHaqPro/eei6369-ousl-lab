
# syntax=docker/dockerfile:1.7

# --------------------------------
# Stage 1: Build
# --------------------------------
FROM eclipse-temurin:21-jdk-alpine AS build

WORKDIR /app

# Copy Maven Wrapper and project configuration first
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x mvnw

# Cache Maven dependencies between builds
RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw -B dependency:go-offline

# Copy application source
COPY src ./src

# Build and test the application
RUN --mount=type=cache,target=/root/.m2 \
    ./mvnw -B clean verify


# --------------------------------
# Stage 2: Runtime
# --------------------------------
FROM eclipse-temurin:21-jre-alpine AS runtime

WORKDIR /app

# Create a non-root user
RUN addgroup -S -g 10001 appgroup \
    && adduser -S -D -H -u 10001 \
       -G appgroup appuser

COPY --from=build --chown=10001:10001 \
    /app/target/*.jar /app/app.jar

USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
