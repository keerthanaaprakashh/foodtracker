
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
public class FoodWaste
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Food name cannot be empty")
    private String foodName;

    @PositiveOrZero(message="Quantity prepared cannot be negative")
    private double quantityPrepared;

    @PositiveOrZero(message="Quantity wasted cannot be negative")
    private double quantityWasted;

    @NotNull(message="Date is required")
    private LocalDate date;

    public FoodWaste()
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

    public double getQuantityPrepared()
    {
        return quantityPrepared;
    }

    public void setQuantityPrepared(double quantityPrepared)
    {
        this.quantityPrepared=quantityPrepared;
    }

    public double getQuantityWasted()
    {
        return quantityWasted;
    }

    public void setQuantityWasted(double quantityWasted)
    {
        this.quantityWasted=quantityWasted;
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
