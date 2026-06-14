package com.nitish.bankingsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bankingOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Banking Management System API")
                                .description("REST APIs for Banking Management System")
                                .version("v1.0")
                                .contact(
                                        new Contact()
                                                .name("Nitish Kumar")
                                                .email("meganitish@gmail.com")
                                )
                );
    }
}