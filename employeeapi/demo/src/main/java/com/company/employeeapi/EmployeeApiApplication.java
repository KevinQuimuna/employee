package com.company.employeeapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Clase principal de la aplicación Employee API
 * Configuración de Spring Boot con JPA Auditing habilitado
 */
@SpringBootApplication
@EnableJpaAuditing
public class EmployeeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApiApplication.class, args);
		System.out.println("===========================================");
		System.out.println("   Employee API Started Successfully!");
		System.out.println("   Access at: http://localhost:8080");
		System.out.println("   Health Check: http://localhost:8080/api/v1/employees/health");
		System.out.println("===========================================");
	}
}