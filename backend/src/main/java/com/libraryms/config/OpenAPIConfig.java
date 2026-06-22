package com.libraryms.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("LibraryMS API")
                        .description("Library Management System — SCDD Demo. See .ai/ directory for full context.")
                        .version("1.0.0"));
    }
}
