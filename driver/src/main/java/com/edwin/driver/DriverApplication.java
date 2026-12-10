package com.edwin.driver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class}, scanBasePackages = {"com.edwin.driver", "com.edwin.commons"})
public class DriverApplication {
	public static void main(String[] args) {
		SpringApplication.run(DriverApplication.class, args);
	}

}
