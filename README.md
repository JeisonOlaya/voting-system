# Sistema de Votaciones - API RESTful

API RESTful desarrollada en **Java 17** y **Spring Boot** para gestionar un sistema de votaciones electrónicas con seguridad JWT, paginación y estadísticas en tiempo real.

---

## 🚀 Tecnologías Utilizadas

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.x
* **Base de Datos:** PostgreSQL
* **Seguridad:** Spring Security + JWT (JSON Web Tokens)
* **Documentación:** OpenAPI / Swagger UI
* **Construcción:** Maven

---

## 🛠️ Requisitos Previos

1. Java JDK 17 o superior instalado.
2. PostgreSQL corriendo en local (Puerto `5432`).
3. Base de datos creada con el nombre `voting_db`.

---

## 🏁 Instrucciones de Ejecución

1. Clona el repositorio:
   ```bash
   git clone https://github.com/JeisonOlaya/voting-system.git
   cd voting-system
2. Configura las credenciales de PostgreSQL
   ```bash
   spring.datasource.url=jdbc:postgresql://localhost:5432/voting_db
   spring.datasource.username=postgres
   spring.datasource.password=TU_CONTRASEÑA
3. Ejecuta la aplicación desde la consola o tu IDE:
   ```bash
   ./mvnw spring-boot:run
4. Accede a la documentación interactiva (Swagger):
   ```bash
   http://localhost:8080/swagger-ui.html
## Autenticación (JWT)

1. Endpoint: POST /auth/login
   ```bash
   {
   "email": "maria.gomez@test.com"
   }