package com.example.spring_ecom_one;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication
//public class SpringEcomOneApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(SpringEcomOneApplication.class, args);
//	}
//
//}

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class SpringEcomOneApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(SpringEcomOneApplication.class, args);
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SpringEcomOneApplication.class);
	}
}

