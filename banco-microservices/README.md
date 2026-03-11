# Banco Microservices - Arquitectura Senior

Sistema bancario basado en arquitectura de microservicios con Java Spring Boot.


## Tecnologías

- Java 17 / Spring Boot 3.2
- Spring Data JPA / Hibernate
- Spring AMQP (RabbitMQ)
- PostgreSQL
- Docker & Docker Compose
- JUnit 5 / Mockito

## Requisitos Previos

- JDK 17+
- Maven 3.8+ (o usar el Maven Wrapper incluido)
- Docker & Docker Compose
- Postman 9.x

## Compilación

```bash
mvn clean package
# o con wrapper: ./mvnw clean package
```

## Despliegue con Docker

```bash
cd C:\Users\Julio David\Desktop\software\banco-microservices
docker-compose up -d
```

Servicios disponibles:
- **Cliente-Persona API**: http://localhost:8081/api/clientes
- **Cuenta-Movimientos API**: http://localhost:8082/api/cuentas, /api/movimientos
- **Reportes**: http://localhost:8082/api/reportes
- **RabbitMQ Management**: http://localhost:15672 (guest/guest)

## Ejecución Local (sin Docker)

1. Iniciar PostgreSQL y RabbitMQ
2. `mvn spring-boot:run -pl cliente-persona-service`
3. `mvn spring-boot:run -pl cuenta-movimientos-service`

## Base de Datos

Script: `BaseDatos.sql` - Ejecutar contra PostgreSQL para crear esquemas.

## Postman

Importar `Banco_Microservices_Postman.json` para validar endpoints.
