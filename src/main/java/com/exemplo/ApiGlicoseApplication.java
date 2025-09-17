package com.exemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.exemplo")
@EnableJpaRepositories(basePackages = "com.exemplo.repository")
@EntityScan(basePackages = "com.exemplo.model")
public class ApiGlicoseApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGlicoseApplication.class, args);
	}

}
