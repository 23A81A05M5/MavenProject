package com.abc.demo.FirstSpringBootMavenProject;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FoodRepository  extends JpaRepository<FoodEntity, Integer> {
	
	FoodEntity findByFoodName(String name);
	FoodEntity findByFoodRating(int rating);
	FoodEntity findByFoodNameAndFoodRating(String name,int rating);
	FoodEntity findByFoodRatingGreaterThan(int rating);
	FoodEntity findByFoodNameContaining(String name);
	
}
