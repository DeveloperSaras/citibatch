package com.sks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DrinksMenuAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(DrinksMenuAppApplication.class, args);
	}

}
