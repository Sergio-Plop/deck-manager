FROM maven:3.10-eclipse-temurin-27 AS builder
WORKDIR /build

COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package -DskipTests


FROM eclipse-temurin:27-jre-alpine
WORKDIR /app

RUN addgroup -S appgroup && adduser -S sslink -G appgroup

COPY --from=builder /build/target/*.jar app.jar

RUN chown -R sslink:appgroup /app
USER sslink

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]