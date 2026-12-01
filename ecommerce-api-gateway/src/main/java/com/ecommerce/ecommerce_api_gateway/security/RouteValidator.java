package com.ecommerce.ecommerce_api_gateway.security;

import org.springframework.http.HttpMethod;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
public class RouteValidator {

	// Kisi bhi method se bina token ke chalenge
	private static final List<String> OPEN_ANY_METHOD = List.of("/api/auth/register", "/api/auth/login", "/eureka");

	// Sirf GET (products dekhna/search/filter) bina token ke chalega
	private static final List<String> OPEN_GET_ONLY = List.of("/api/products", "/api/categories");

	/** true = token chahiye */
	public final Predicate<ServerHttpRequest> isSecured = request -> {
		String path = request.getURI().getPath();

		if (HttpMethod.OPTIONS.equals(request.getMethod())) {
			return false; // CORS preflight
		}
		if (OPEN_ANY_METHOD.stream().anyMatch(path::startsWith)) {
			return false;
		}
		if (HttpMethod.GET.equals(request.getMethod()) && OPEN_GET_ONLY.stream().anyMatch(path::startsWith)) {
			return false;
		}
		return true;
	};
}