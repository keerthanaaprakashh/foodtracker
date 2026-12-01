
package com.example.foodtracker.controller;

import com.example.foodtracker.bean.DemandPrediction;
import com.example.foodtracker.service.DemandPredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/predictions")
public class DemandPredictionController
{
    @Autowired
    private DemandPredictionService service;

    @PostMapping
    public DemandPrediction addPrediction(@Valid @RequestBody DemandPrediction prediction)
    {
        return service.addPrediction(prediction);
    }

    @GetMapping
    public List<DemandPrediction> getAllPredictions()
    {
        return service.getAllPredictions();
    }

    @GetMapping("/{id}")
    public DemandPrediction getPredictionById(@PathVariable Long id)
    {
        return service.getPredictionById(id);
    }

    @DeleteMapping("/{id}")
    public void deletePrediction(@PathVariable Long id)
    {
        service.deletePrediction(id);
    }

    @GetMapping("/calculate/{foodName}")
    public double calculateDemand(@PathVariable String foodName)
    {
        return service.predictDemand(foodName);
    }
}
