
package com.example.foodtracker.dao;

import com.example.foodtracker.bean.FoodWaste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodWasteDAO extends JpaRepository<FoodWaste, Long>
{
}
