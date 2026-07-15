package com.app.UrlShortnerService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class UrlShortnerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UrlShortnerServiceApplication.class, args);
	}

}
