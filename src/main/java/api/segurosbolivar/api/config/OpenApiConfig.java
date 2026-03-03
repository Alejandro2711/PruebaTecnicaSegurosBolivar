package api.segurosbolivar.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI / Swagger UI.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI aseguradoraOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Seguros Bolivar API")
                        .description("Sistema de gestión de clientes y pólizas (Vida, Vehículo, Salud)")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("Alejandro Rodriguez")
                                .email("alejandro010916@hotmail.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Desarrollo")
                ));
    }
}
