
package com.example.foodtracker.dao;

import com.example.foodtracker.bean.DemandPrediction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandPredictionDAO extends JpaRepository<DemandPrediction, Long>
{
}
