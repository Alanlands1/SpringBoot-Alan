package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.repository.FoodItemRepositoy;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    private final FoodItemRepositoy foodItemRepositoy;

    public FoodItemController(FoodItemRepositoy foodItemRepositoy) {
        this.foodItemRepositoy = foodItemRepositoy;
    }
    
    
    // Get all food items (Read)
    @GetMapping
    public List<FoodItems> getAllFoodItems(){ 
        return foodItemRepositoy.findAll();
    } 
    
    
    //Post a food item (Create)
    @PostMapping
    public FoodItems createFoodItem(FoodItems foodItem){
        return foodItemRepositoy.save(foodItem);
    }
    
    //Get food item by id (Read)
    @GetMapping("/{id}")
    public FoodItems getFoodItemById(@PathVariable int id){
        return foodItemRepositoy.findById((long) id).orElse(null);
    }
    
    //Update food item by id (Update)
    @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable int id, FoodItems foodItemDetails){
        FoodItems foodItem = foodItemRepositoy.findById((long) id).orElse(null);
        if(foodItem != null){
            foodItem.setName(foodItemDetails.getName());
            foodItem.setPrice(foodItemDetails.getPrice());
            return foodItemRepositoy.save(foodItem);   
        }
        return null;
    }
    
    
    //Delete food item by id (Delete)
    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable int id){
        foodItemRepositoy.deleteById((long) id);
    }
    
    
}
