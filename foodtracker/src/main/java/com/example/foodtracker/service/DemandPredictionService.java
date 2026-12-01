
package com.example.foodtracker.service;

import com.example.foodtracker.bean.DemandPrediction;
import com.example.foodtracker.bean.FoodWaste;
import com.example.foodtracker.dao.DemandPredictionDAO;
import com.example.foodtracker.dao.FoodWasteDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandPredictionService
{
    @Autowired
    private DemandPredictionDAO dao;

    @Autowired
    private FoodWasteDAO foodWasteDAO;

    public DemandPrediction addPrediction(DemandPrediction prediction)
    {
        return dao.save(prediction);
    }

    public List<DemandPrediction> getAllPredictions()
    {
        return dao.findAll();
    }

    public DemandPrediction getPredictionById(Long id)
    {
        return dao.findById(id).orElse(null);
    }

    public void deletePrediction(Long id)
    {
        dao.deleteById(id);
    }

    public double predictDemand(String foodName)
    {
        List<FoodWaste> records=foodWasteDAO.findAll();
        double total=0;
        int count=0;

        for(FoodWaste food:records)
        {
            if(food.getFoodName().equalsIgnoreCase(foodName))
            {
                total+=food.getQuantityPrepared()-food.getQuantityWasted();
                count++;
            }
        }

        if(count==0)
        {
            return 0;
        }

        return Math.ceil(total/count);
    }
}
