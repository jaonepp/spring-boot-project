package com.web.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.lang.model.util.Elements;

@Configuration
public class SwaggerConfig {

    private Contact contato() {
        return new Contact()
                .name("Jaone")
                .url("http://localhost:8080/swagger-ui/index.html")
                .email("eu@meusite.com.br");
    }


    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Usuários")
                        .version("1.0")
                        .description("Documentação da API de gerenciamento de usuários")
                        .contact(contato()));
    }

}
