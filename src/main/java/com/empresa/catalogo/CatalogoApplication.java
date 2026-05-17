package com.empresa.catalogo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicacion Spring Boot.
 *
 * @OpenAPIDefinition declara la metadata global que aparecera en el encabezado
 * de Swagger UI (http://localhost:8080/swagger-ui.html).
 */
@OpenAPIDefinition(
        info = @Info(
                title = "API Catalogo de Productos",
                version = "1.0",
                description = "API REST para la gestion del catalogo de productos. " +
                        "Implementa SOLID, DAO/DTO, Factory, manejo global de errores, " +
                        "logging con SLF4J/Logback y documentacion OpenAPI.",
                contact = @Contact(name = "Brian Oropeza", email = "brian.oropeza@udes.edu.co")
        )
)
@SpringBootApplication
public class CatalogoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatalogoApplication.class, args);
    }
}
