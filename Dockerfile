# =============================================================================
# Stage 1 – Builder  (Eclipse Temurin JDK 21 · Alpine)
# =============================================================================
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /build

# ── Layer 1: Maven wrapper + POM ─────────────────────────────────────────────
# Copied before source code so that this layer (and the dependency-download
# layer below) is only invalidated when pom.xml or the wrapper changes.
COPY mvnw pom.xml ./
COPY .mvn  .mvn/
RUN chmod +x mvnw

# ── Layer 2: Pre-download all dependencies (cached independently of src) ──────
RUN ./mvnw dependency:go-offline -q --no-transfer-progress

# ── Layer 3: Application source ───────────────────────────────────────────────
COPY src src/

# ── Layer 4: Build & rename JAR ───────────────────────────────────────────────
# Tests are skipped here – they must be executed in CI before building the image.
RUN ./mvnw package -DskipTests --no-transfer-progress \
    && mv target/fruit-api-MySQL-*.jar target/fruit-api-MySQL.jar

# =============================================================================
# Stage 2 – Runtime  (Eclipse Temurin JRE 21 · Alpine – lightweight)
# Only the JRE and the final JAR are present in this image.
# =============================================================================
FROM eclipse-temurin:21-jre-alpine AS runtime

# ── Non-root user (security best practice) ────────────────────────────────────
RUN addgroup -S appgroup \
    && adduser  -S appuser -G appgroup

WORKDIR /app

# ── Copy only the built JAR from the builder stage ────────────────────────────
COPY --from=builder --chown=appuser:appgroup \
     /build/target/fruit-api-MySQL.jar /app/fruit-api-MySQL.jar

# ── Switch to non-root user ───────────────────────────────────────────────────
USER appuser

# ── MySQL environment variables ───────────────────────────────────────────────
# All three can be overridden at runtime:
#   docker run -e DB_URL=... -e DB_USERNAME=... -e DB_PASSWORD=... ...
#   or via an .env file / Docker Compose environment section.
ENV DB_URL="jdbc:mysql://mysql:3306/fruit_api_mysql?createDatabaseIfNotExist=true&serverTimezone=UTC" \
    DB_USERNAME="root" \
    DB_PASSWORD=""

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/fruit-api-MySQL.jar"]

