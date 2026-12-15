package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FoodRecommendationService {

    private final FoodService foodService;

    @Autowired
    public FoodRecommendationService(@Qualifier("nonVegFoodService") FoodService foodService) {
        this.foodService = foodService;
        System.out.println("FoodRecommendationService initialized with NonVegFoodService");
    }

    public Map<String, Object> getRecommendedFood() {
        return foodService.getFoodDetails();
    }
}
