package com.example.library.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI libraryOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Library Catalogue API")
                .version("1.0")
                .description("Workshop API built with Spring Boot, JPA and MySQL"));
    }
}
