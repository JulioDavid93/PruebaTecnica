FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /workspace

COPY pom.xml .
COPY cliente-persona-service/pom.xml cliente-persona-service/
COPY cuenta-movimientos-service/pom.xml cuenta-movimientos-service/

RUN apk add --no-cache maven
RUN mvn dependency:go-offline -B -pl cuenta-movimientos-service -am

COPY cliente-persona-service cliente-persona-service
COPY cuenta-movimientos-service cuenta-movimientos-service
RUN mvn package -pl cuenta-movimientos-service -am -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /workspace/cuenta-movimientos-service/target/cuenta-movimientos-service-1.0.0.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
