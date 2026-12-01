
package com.example.foodtracker.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

@Entity
public class DemandPrediction
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Food name cannot be empty")
    private String foodName;

    @PositiveOrZero(message="Predicted quantity cannot be negative")
    private double predictedQuantity;

    @NotNull(message="Date is required")
    private LocalDate date;

    public DemandPrediction()
    {
    }

    public Long getId()
    {
        return id;
    }

    public String getFoodName()
    {
        return foodName;
    }

    public void setFoodName(String foodName)
    {
        this.foodName=foodName;
    }

    public double getPredictedQuantity()
    {
        return predictedQuantity;
    }

    public void setPredictedQuantity(double predictedQuantity)
    {
        this.predictedQuantity=predictedQuantity;
    }

    public LocalDate getDate()
    {
        return date;
    }

    public void setDate(LocalDate date)
    {
        this.date=date;
    }
}
