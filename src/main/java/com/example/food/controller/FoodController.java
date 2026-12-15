package com.example.food.controller;

import com.example.food.service.FoodRecommendationService;
import com.example.food.service.FoodService;
import com.example.food.service.NonVegFoodService;
import com.example.food.service.VegFoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService defaultFoodService;
    private final VegFoodService vegFoodService;
    private final NonVegFoodService nonVegFoodService;
    private final FoodRecommendationService foodRecommendationService;

    @Autowired
    public FoodController(
            FoodService defaultFoodService,
            @Qualifier("vegFoodService") VegFoodService vegFoodService,
            @Qualifier("nonVegFoodService") NonVegFoodService nonVegFoodService,
            FoodRecommendationService foodRecommendationService) {
        this.defaultFoodService = defaultFoodService;
        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
        this.foodRecommendationService = foodRecommendationService;
    }

    @GetMapping("/default")
    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/veg")
    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    @GetMapping("/nonveg")
    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/recommendation")
    public Map<String, Object> getRecommendation() {
        return foodRecommendationService.getRecommendedFood();
    }
}
