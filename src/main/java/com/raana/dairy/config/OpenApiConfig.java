
package com.raana.dairy.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI raanaDairyOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Raana Dairy API")
                        .description(
                                "REST API documentation for Raana Dairy, " +
                                "a dairy manufacturing, inventory and " +
                                "consignment management system."
                        )
                        .version("v1.0.0")
                );
    }
}

