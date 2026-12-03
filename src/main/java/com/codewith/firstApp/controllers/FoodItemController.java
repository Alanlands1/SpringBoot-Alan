package com.codewith.firstApp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewith.firstApp.entity.FoodItems;
import com.codewith.firstApp.exception.FoodNotFoundException;
import com.codewith.firstApp.repository.FoodItemRepositoy;

import jakarta.validation.Valid;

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
    public FoodItems createFoodItem(@Valid @RequestBody FoodItems foodItem){
        return foodItemRepositoy.save(foodItem);
    }
    
    //Get food item by id (Read)
    @GetMapping("/{id}")
    public FoodItems getFoodItemById(@PathVariable int id){
        return foodItemRepositoy.findById((long) id)
                .orElseThrow(() -> new FoodNotFoundException("Food not found with id " + id));
    }
    
    //Update food item by id (Update)
    @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable int id, @Valid @RequestBody FoodItems foodItemDetails){
        FoodItems foodItem = foodItemRepositoy.findById((long) id)
                .orElseThrow(() -> new FoodNotFoundException("Food not found with id " + id));
        foodItem.setName(foodItemDetails.getName());
        foodItem.setPrice(foodItemDetails.getPrice());
        return foodItemRepositoy.save(foodItem);
    }
    
    
    //Delete food item by id (Delete)
    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable int id){
        if(!foodItemRepositoy.existsById((long) id)){
            throw new FoodNotFoundException("Food not found with id " + id);
        }
        foodItemRepositoy.deleteById((long) id);
    }
    
    
}
