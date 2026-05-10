# Price Service - Inditex Technical Test

Servicio REST construido con **Spring Boot 3.2.5** y **Java 17** para la consulta de precios de productos en fechas especificas, gestionando prioridades entre diferentes tarifas aplicables.

## 1. Arquitectura y Diseño
La aplicacion sigue los principios de la **Arquitectura Hexagonal (Puertos y Adaptadores)** y **Domain-Driven Design (DDD)** para garantizar el desacoplamiento:

- **Domain:** Contiene la logica de negocio pura (Entidades y Modelos) sin dependencias de frameworks.
- **Application:** Contiene los Casos de Uso que orquestan la logica de negocio.
- **Infrastructure:** Adaptadores externos (Base de Datos H2 con JPA, Controladores REST, Global Exception Handler).

### Decisiones Tecnicas:
- **Base de Datos:** H2 (En memoria) para facilitar la ejecucion inmediata.
- **Validacion:** Uso de Bean Validation para asegurar la integridad de los datos de entrada.
- **Gestión de Excepciones:** Handler global para transformar excepciones de dominio en respuestas REST estandarizadas (JSON con códigos 404/400).
- **API First:** Documentación interactiva integrada con Swagger para facilitar el consumo de la API.

## 2. Tecnologias Utilizadas
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- H2 Database
- Lombok
- Maven
- **JUnit 5** & **Mockito** (Testing).
- **SpringDoc OpenAPI** (Documentación interactiva)
- **Docker** (Contenerización).

## 3. Requisitos Previos
- JDK 17 instalado.
- Maven 3.9+ instalado.

## 4. Ejecucion
Para arrancar la aplicacion, ejecuta el siguiente comando en la raiz del proyecto:

```bash
mvn spring-boot:run
````

## 5. Guía de Uso y Documentación

### Opción A: Acceso Local
La aplicación se levanta por defecto en el puerto `8080`.
- **URL Base:** `http://localhost:8080`

### Opción B: Ejecución con Docker (Recomendado)
Para desplegar la aplicación sin necesidad de instalar Java o Maven localmente:

- **Construir la imagen:**

 ```bash
   docker build -t price-service .
   ```
   
- **Lanzar el contenedor:**

```bash
   docker run -d -p 8080:8080 --name price-service-container price-service
   ````

### Documentación Interactiva (Swagger UI)
Para explorar todos los endpoints, esquemas de datos y realizar pruebas en vivo:
- **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

---