package com.example.food.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.food.entity.FoodOrder;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
}