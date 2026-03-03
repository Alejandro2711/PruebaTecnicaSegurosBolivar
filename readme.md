# 📌 ApiSegurosBolivar

Api para la gestion de clientes y polizas de vida, vehiculo y salud.  
desarrollada en Java con Spring Boot

---

## 🚀 Tecnologías Utilizadas

- Java 17 (o versión usada)
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- SQL Server
- Git
- mapstruct
- lombok
- OPENAPI / SWAGGER

---

## 📂 Arquitectura

El proyecto sigue una arquitectura en capas:

- **Controller** → Maneja las peticiones HTTP.
- **Service** → Contiene la lógica de negocio.
- **Persistance** → Acceso a datos mediante JPA.
- **Domain** → Representación de las tablas en base de datos.
- **DTO** → Objetos para transferencia de datos.
- **Exception Handling** → Manejo centralizado de errores.

---

## ⚙️ Configuración del Proyecto

- Tener la version mas reciente de java en lo posible
- tener instalado sqlserver y habilidado el tcp ip
![alt text](image.png)
- tener algun usuario configurado para poder acceder por conexion o modificar la conexion en [application.properties](src/main/resources/application.properties)
- importar la base de datos [SegurosBolivar.bak](Bd/SegurosBolivar.bak)
- Ejecutar el proyecto y abrir la Url http://localhost:8080/swagger-ui/index.html en el navegador
- en caso de que se quiera cambiar el puerto de puede realizar desde [application.properties](src/main/resources/application.properties)

