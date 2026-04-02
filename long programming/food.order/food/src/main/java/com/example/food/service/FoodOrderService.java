package com.example.food.service;

import com.example.food.entity.FoodOrder;
import com.example.food.Repository.FoodOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodOrderService {

    @Autowired
    private FoodOrderRepository repository;

    public FoodOrder saveOrder(FoodOrder order) {
        return repository.save(order);
    }

    public List<FoodOrder> getAllOrders() {
        return repository.findAll();
    }
}