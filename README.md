# Catálogo de Productos — Post-Contenido 2 (U11)

**Logging con SLF4J/Logback y Documentación con Swagger/OpenAPI**

Autor: Brian Oropeza
Asignatura: Programación Web — Unidad 11 (Buenas Prácticas y Patrones de Diseño)
Año: 2026

---

## 1. Descripción

Continuación del Post-Contenido 1. Sobre la misma aplicación de catálogo de productos
(SOLID + DAO/DTO + Factory + `@RestControllerAdvice`) se agregan:

- **Logging con SLF4J** integrado en la capa de servicio, con niveles apropiados
  (INFO / DEBUG / WARN) y placeholders `{}` en lugar de concatenación.
- **Configuración de Logback** (`logback-spring.xml`) con dos appenders:
  - `CONSOLA`: `ConsoleAppender` con formato `HH:mm:ss LEVEL logger - mensaje`.
  - `ARCHIVO`: `RollingFileAppender` con rotación diaria y 30 días de historial.
- **Documentación interactiva con springdoc-openapi** accesible en Swagger UI:
  anotaciones `@OpenAPIDefinition`, `@Tag`, `@Operation`, `@ApiResponse`,
  `@Parameter` y `@Schema` en endpoints y DTOs.

---

## 2. Ejecución

Desde la raíz del proyecto:

```bash
mvn clean compile
mvn spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

### URLs útiles

| URL                                                | Descripción                                  |
|----------------------------------------------------|----------------------------------------------|
| `http://localhost:8080/api/productos`              | API REST                                     |
| `http://localhost:8080/swagger-ui.html`            | **Swagger UI** (documentación interactiva)   |
| `http://localhost:8080/api-docs`                   | JSON crudo de la especificación OpenAPI 3    |
| `http://localhost:8080/h2-console`                 | Consola H2 (JDBC URL `jdbc:h2:mem:catalogodb`) |




## 3. Verificación de los Checkpoints

### Checkpoint 1 — SLF4J en el servicio

1. `mvn spring-boot:run`
2. Hacer un POST y un GET a `/api/productos` (Thunder Client, Postman o curl).
3. En la consola deben aparecer líneas como:
   ```
   23:15:02 INFO  c.e.c.s.ProductoServiceImpl - Creando producto: nombre=Laptop, categoria=ELECTRONICA
   23:15:02 INFO  c.e.c.s.ProductoServiceImpl - Producto creado exitosamente con id=1
   ```

📸 **Evidencia 1:** captura de la consola con los mensajes de log.

### Checkpoint 2 — Archivo de log con rotación

Tras realizar operaciones, abrir el archivo `logs/catalogo.log`:

```bash
cat logs/catalogo.log
```

Debe contener líneas con el formato extendido:
```
2026-05-17 23:15:02 INFO  com.empresa.catalogo.service.ProductoServiceImpl - Creando producto: nombre=Laptop, categoria=ELECTRONICA
```

📸 **Evidencia 2:** captura del archivo abierto en el editor o de la terminal con `cat logs/catalogo.log`.

### Checkpoint 3 — Swagger UI

Abrir en el navegador: `http://localhost:8080/swagger-ui.html`

Debe mostrar:
- Título "API Catálogo de Productos"
- Tag "Productos" con los 4 endpoints (POST, GET por id, GET todos, DELETE)
- Cada endpoint con sus códigos de respuesta documentados (200, 201, 400, 404, 204)
- Al expandir un endpoint, los esquemas de `ProductoRequestDTO` y `ProductoResponseDTO` con descripciones y ejemplos.

📸 **Evidencia 3:** captura de Swagger UI con al menos un endpoint expandido.

---

