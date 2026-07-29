package com.library.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route for Student Service
                .route("student-service", r -> r.path("/students/**")
                        .uri("lb://student-service"))

                // Route for Book Service
                .route("book-service", r -> r.path("/books/**")
                        .uri("lb://book-service"))

                .build();
    }
}