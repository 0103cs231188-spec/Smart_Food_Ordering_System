package com.example.food.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Primary
public class VegFoodService implements FoodService {

    public VegFoodService() {
        System.out.println("VegFoodService bean is being initialized (Eager - @Primary)");
    }

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> food = new HashMap<>();
        food.put("foodType", "Vegetarian");
        food.put("foodName", "Paneer Butter Masala");
        food.put("price", 220);
        food.put("availability", "Available");
        return food;
    }
}
