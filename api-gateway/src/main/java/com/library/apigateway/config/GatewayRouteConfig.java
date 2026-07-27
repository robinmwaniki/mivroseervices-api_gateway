package com.library.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;


import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouterFunction<ServerResponse> gatewayRoutes() {
        return route("student-service")
                .route(path("/students/**"), http())

                .before(uri("http://localhost:8082"))
                .build()
                .and(route("book-service")
                        .route(path("/books/**"), http())

                        .before(uri("http://localhost:8083"))
                        .build());
    }
}