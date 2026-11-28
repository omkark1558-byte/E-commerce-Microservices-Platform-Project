package com.ecommerce.ecommerce_eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer // 👈 Yeh server ko Eureka Server banata hai
public class EcommerceEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceEurekaServerApplication.class, args);
	}
}