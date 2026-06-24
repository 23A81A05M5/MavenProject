package com.abc.demo.FirstSpringBootMavenProject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FoodService {
//	This FoodService class required methods which are present
//	inside FoodRepository
	
	@Autowired
	FoodRepository foodRepo;
	
	public void insertFoodDetails()
	{
		FoodEntity f1 = new FoodEntity();
		f1.setFoodID(1);
		f1.setFoodName("Idly");
		f1.setFoodCost(100);
		f1.setFoodRating(4);
		
		foodRepo.save(f1);
		
		FoodEntity f2 = new FoodEntity();
		f2.setFoodID(2);
		f2.setFoodName("Dosa");
		f2.setFoodCost(300);
		f2.setFoodRating(3);
		
		foodRepo.save(f1);
		foodRepo.save(f2);
		System.out.println("Data is saved successfully!");
	}
	public void readAllTheFoods()
	{
		List<FoodEntity> foodDetails = foodRepo.findAll();
		for(FoodEntity i : foodDetails)
		{
			System.out.println(i.getFoodID());
			System.out.println(i.getFoodName());
			System.out.println(i.getFoodCost());
			System.out.println(i.getFoodRating());
			System.out.println("------------------");
			
		}
	}
	
	public void readFoodUsingID()
	{
		FoodEntity
		FoodEntity foodInfo=foodRepo.findById(2).get();
		System.out.println(foodInfo.getFoodID());
		System.out.println(foodInfo.getFoodName());
		System.out.println(foodInfo.getFoodCost());
		System.out.println(foodInfo.getFoodRating());
	}
	
	public void deleteParticularFood()
	{
		foodRepo.deleteById(2);
		System.out.println("Food is deleted successfully");
	}
	public void readFoodByName()
	{
	    FoodEntity foodInfo = foodRepo.findByFoodName("Idly");

	    System.out.println(foodInfo.getFoodID());
	    System.out.println(foodInfo.getFoodName());
	    System.out.println(foodInfo.getFoodCost());
	    System.out.println(foodInfo.getFoodRating());
	}
	public void readFoodByRating()
	{
	    FoodEntity foodInfo = foodRepo.findByFoodRating(4);

	    System.out.println(foodInfo.getFoodID());
	    System.out.println(foodInfo.getFoodName());
	    System.out.println(foodInfo.getFoodCost());
	    System.out.println(foodInfo.getFoodRating());
	}
	public void readFoodByNameAndRating()
	{
	    FoodEntity foodInfo =
	            foodRepo.findByFoodNameAndFoodRating("Idly",4);

	    System.out.println(foodInfo.getFoodID());
	    System.out.println(foodInfo.getFoodName());
	    System.out.println(foodInfo.getFoodCost());
	    System.out.println(foodInfo.getFoodRating());
	}
	
	

}