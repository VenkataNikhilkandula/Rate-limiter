package com.ratelimiter.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customSwagger() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Distributed API Rate Limiter")
                                .version("1.0")
                                .description(
                                        "Distributed Rate Limiting System using Spring Boot and Redis")
                                .contact(
                                        new Contact()
                                                .name("API Team")
                                                .email("support@ratelimiter.com")
                                )
                );
    }
}