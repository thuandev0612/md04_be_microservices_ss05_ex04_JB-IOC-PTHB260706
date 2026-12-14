package com.example.apigateway.filter;

import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class GatewayErrorHeaderFilter implements WebFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        // Lỗi phát sinh trước khi khớp route sẽ không đi qua GlobalFilter.
        return chain.filter(exchange).doOnError(error -> {
            var response = exchange.getResponse();
            if (!response.isCommitted()) {
                response.getHeaders().set("X-System-Name", "Api-Gateway-System");
            }
        });
    }
}
