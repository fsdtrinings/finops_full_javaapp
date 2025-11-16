package com.mkj.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
public class AppSeeder {

	  //@Bean
	    public CommandLineRunner runAllSeeders(EmployeeSeeder employeeSeeder, ProjectSeeder projectSeeder) {
	        return args -> {
	            System.out.println("=== Starting AppSeeder ===");
	            
	            projectSeeder.seed();   
	            employeeSeeder.seed();  
	            
	            System.out.println("=== Seeding Complete ===");
	        };
	    }

	    // register them as beans
	   // @Bean
	    public EmployeeSeeder employeeSeeder() {
	        return new EmployeeSeeder();
	    }

	// @Bean
	    public ProjectSeeder projectSeeder() {
	        return new ProjectSeeder();
	    }
	
}
