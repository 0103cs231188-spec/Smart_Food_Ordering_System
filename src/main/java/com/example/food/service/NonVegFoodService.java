package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    public NonVegFoodService() {
        System.out.println("NonVegFoodService bean is being initialized (Lazy - @Lazy)");
    }

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> food = new HashMap<>();
        food.put("foodType", "Non-Vegetarian");
        food.put("foodName", "Chicken Biryani");
        food.put("price", 280);
        food.put("availability", "Available");
        return food;
    }
}
