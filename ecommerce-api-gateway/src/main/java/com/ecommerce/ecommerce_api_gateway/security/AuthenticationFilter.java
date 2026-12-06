package com.ecommerce.ecommerce_api_gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

	private static final String H_EMAIL = "X-User-Email";
	private static final String H_ROLE = "X-User-Role";

	private final RouteValidator validator;
	private final JwtUtil jwtUtil;

	public AuthenticationFilter(RouteValidator validator, JwtUtil jwtUtil) {
		super(Config.class);
		this.validator = validator;
		this.jwtUtil = jwtUtil;
	}

	@Override
	public GatewayFilter apply(Config config) {
		return (exchange, chain) -> {
			
			// Client ke bheje hue X-User-* headers hamesha hata do (spoofing se bachne ke
			// liye)
			
			ServerHttpRequest request = exchange.getRequest().mutate().headers(h -> {
				h.remove(H_EMAIL);
				h.remove(H_ROLE);
			}).build();

			if (validator.isSecured.test(request)) {
				String header = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
				if (header == null || !header.startsWith("Bearer ")) {
					return unauthorized(exchange);
				}
				try {
					Claims claims = jwtUtil.parse(header.substring(7));
					request = request.mutate().header(H_EMAIL, claims.getSubject())
							.header(H_ROLE, String.valueOf(claims.get("role"))).build();
				} catch (JwtException | IllegalArgumentException e) {
					return unauthorized(exchange);
				}
			}
			return chain.filter(exchange.mutate().request(request).build());
		};
	}

	private Mono<Void> unauthorized(ServerWebExchange exchange) {
		exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		return exchange.getResponse().setComplete();
	}

	public static class Config {
	}
}