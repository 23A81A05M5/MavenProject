package com.abc.demo.FirstSpringBootMavenProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstSpringBootMavenProjectApp implements CommandLineRunner {

	@Autowired
	FoodService foodService;
	
	public static void main(String[] args) {
		SpringApplication.run(FirstSpringBootMavenProjectApp.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		//foodService.insertFoodDetails();
		//foodService.readAllTheFoods();
		//foodService.readFoodUsingID();
		//foodService.deleteParticularFood();
	    //foodService.readFoodByName();
   }
}
