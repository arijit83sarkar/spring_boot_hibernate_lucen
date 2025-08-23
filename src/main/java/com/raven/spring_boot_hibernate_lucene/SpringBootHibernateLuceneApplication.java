package com.raven.spring_boot_hibernate_lucene;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootHibernateLuceneApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootHibernateLuceneApplication.class, args);
        System.out.println("Swagger URL- http://localhost:8090/swagger-ui/index.html");
	}

}
