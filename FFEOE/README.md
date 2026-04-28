# Actividad Formativa BD FFEOE - Spring Boot

Este proyecto es una aplicación de gestión de pedidos realizada con **Spring Boot 3**, **JPA/Hibernate** y **SQLite**. Implementa un modelo de datos basado en un diagrama Entidad-Relación para gestionar Clientes, Productos y sus respectivos Pedidos.

## 🚀 Requisitos previos

- Java 21 o superior.
- Maven (incluido como `mvnw`).

## 🛠️ Despliegue y Ejecución

Para ejecutar el proyecto localmente, sigue estos pasos:

1. **Clonar el repositorio:**
   ```bash
   git clone <url-del-repositorio>
   cd FFEOE
   ```

2. **Ejecutar con Maven:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Acceder a la aplicación:**
   Abre tu navegador y dirígete a: `http://localhost:8080`

## 📂 Estructura del Proyecto

- `src/main/java/com/example/FFEOE/model`: Entidades JPA.
- `src/main/java/com/example/FFEOE/repository`: Interfaces de acceso a datos.
- `src/main/java/com/example/FFEOE/service`: Lógica de negocio.
- `src/main/java/com/example/FFEOE/controller`: Controladores Web.
- `src/main/resources/templates`: Vistas Thymeleaf.
- `src/main/resources/static`: Estilos CSS y recursos estáticos.

## 📝 Documentación Adicional

- [DOCUMENTACION.md](./DOCUMENTACION.md): Explicación detallada de la implementación y apartados de la actividad.
- El diagrama E-R se encuentra en la raíz del proyecto o incluido en la documentación.

---
Desarrollado para la Actividad Formativa de Base de Datos.
