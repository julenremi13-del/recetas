En este README.md se explica paso a paso que es lo que tienes que hacer para visualizar el proyecto.
Es un trabajo realizado con los siguientes tecnologías:
- Backend:
Java 17
Spring Boot
Spring MVC
Spring Data JPA (Hibernate)
Spring Security

- Frontend:
Thymeleaf
HTML5
CSS
JavaScript
Bootstrap 5
Bootstrap Icons

- Base de datos:
MySQL
------------------------------------------------------------------------------------------------
Características principales:
- CRUD de Recetas
Crear recetas con título, descripción, pasos y tiempo de preparación.
Editar recetas existentes.
Eliminar recetas.
Listar recetas en una tabla elegante.

- CRUD de Ingredientes
Crear nuevos ingredientes.
Editar ingredientes existentes.
Eliminarlos con confirmación.
Listado elegante con Bootstrap.

- Relación entre entidades (JPA)
Relación OneToMany / ManyToOne:
Receta 1 ────> N RecetaIngrediente <──── 1 Ingrediente
-------------------------------------------------------------------------------------------------
1️⃣ Clonar el repositorio
git clone https://github.com/julenremi13-del/recetas.git
cd recetas

2️⃣ Crear base de datos
CREATE DATABASE crud_recetas;

3️⃣ Configurar application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/crud_recetas
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

4️⃣ Ejecutar con Maven
mvn spring-boot:run

5️⃣ Abrir en navegador
http://localhost:8080
