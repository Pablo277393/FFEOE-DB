# Documentación de la Actividad Formativa BD FFEOE

## 1. Análisis del Problema
Se ha identificado una necesidad en la empresa para automatizar la gestión de pedidos. El sistema permite registrar clientes, productos y vincularlos a través de pedidos, facilitando el seguimiento de las ventas y el control de stock de forma automatizada.

## 2. Diseño de la Base de Datos
El modelo de datos implementado en Spring Boot utiliza anotaciones JPA para definir las tablas y sus relaciones:

- **Cliente**: Representa a los compradores (ID, Nombre, Email).
- **Producto**: Catálogo de artículos (ID, Nombre, Precio).
- **Pedido**: Registro de una venta vinculada a un cliente (ID, Fecha, Cliente_ID).
- **DetallePedido**: Tabla de unión que permite múltiples productos por pedido con su respectiva cantidad.

### Relaciones:
- Un **Cliente** puede tener muchos **Pedidos** (One-to-Many).
- Un **Pedido** pertenece a un único **Cliente** (Many-to-One).
- Un **Pedido** tiene muchos **Detalles** y un **Producto** aparece en muchos **Detalles** (Many-to-Many descompuesto en One-to-Many hacia la tabla de unión).

## 3. Conexión con la Base de Datos
Se ha configurado **SQLite** como motor de base de datos por su ligereza y facilidad de despliegue. La configuración se encuentra en `application.properties`:
- URL: `jdbc:sqlite:ffeoe.db`
- Driver: `org.sqlite.JDBC`
- Estrategia DDL: `update` (crea las tablas automáticamente al arrancar).

## 4. Implementación de Funcionalidades (CRUD)

### Alta de Registros
Se han implementado formularios en Thymeleaf (`form.html`) que envían datos vía POST a los controladores. Estos utilizan el patrón **Service** para persistir los objetos en la base de datos mediante **JpaRepository**.

### Visualización de Datos
Cada entidad tiene una vista de listado (`list.html`) que recupera todos los registros y los muestra en una tabla estilizada con CSS moderno, permitiendo una lectura clara y profesional.

### Gestión de Registros (Edición y Eliminación)
- **Modificación**: Se reutilizan los formularios de alta, cargando los datos previos del registro seleccionado mediante su ID.
- **Eliminación**: Se ha implementado la funcionalidad de borrado con confirmación previa para evitar pérdidas accidentales de datos.

## 5. Conclusión
La aplicación cumple con todos los requisitos de la actividad, proporcionando una solución robusta y visualmente atractiva para la gestión de datos empresariales utilizando el ecosistema Spring Boot.
