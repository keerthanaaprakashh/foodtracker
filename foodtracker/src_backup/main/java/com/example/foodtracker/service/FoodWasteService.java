
package com.example.foodtracker.service;

import com.example.foodtracker.bean.FoodWaste;
import com.example.foodtracker.dao.FoodWasteDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodWasteService
{
    @Autowired
    private FoodWasteDAO dao;

    public FoodWaste addFoodWaste(FoodWaste foodWaste)
    {
        return dao.save(foodWaste);
    }

    public List<FoodWaste> getAllFoodWaste()
    {
        return dao.findAll();
    }

    public FoodWaste getFoodWasteById(Long id)
    {
        return dao.findById(id).orElse(null);
    }

    public void deleteFoodWaste(Long id)
    {
        dao.deleteById(id);
    }
}
