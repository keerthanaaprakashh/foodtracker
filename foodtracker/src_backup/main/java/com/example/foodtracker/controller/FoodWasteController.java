
package com.example.foodtracker.controller;

import com.example.foodtracker.bean.FoodWaste;
import com.example.foodtracker.service.FoodWasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/foodwaste")
@Validated
public class FoodWasteController
{
    @Autowired
    private FoodWasteService service;

    @PostMapping
    public FoodWaste addFoodWaste(@Valid @RequestBody FoodWaste foodWaste)
    {
        return service.addFoodWaste(foodWaste);
    }

    @GetMapping
    public List<FoodWaste> getAllFoodWaste()
    {
        return service.getAllFoodWaste();
    }

    @GetMapping("/{id}")
    public FoodWaste getFoodWasteById(@PathVariable Long id)
    {
        return service.getFoodWasteById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteFoodWaste(@PathVariable Long id)
    {
        service.deleteFoodWaste(id);
    }
}
