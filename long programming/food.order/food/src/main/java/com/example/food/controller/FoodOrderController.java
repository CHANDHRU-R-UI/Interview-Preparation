    package com.example.food.controller;

import com.example.food.entity.FoodOrder;
import com.example.food.service.FoodOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class FoodOrderController {
    @Autowired
    private FoodOrderService service;

    @PostMapping
    public FoodOrder createOrder(
            @RequestParam String customerName,
            @RequestParam String foodItem,
            @RequestParam int quantity
    ) {
        FoodOrder order = new FoodOrder();
        order.setCustomerName(customerName);
        order.setFoodItem(foodItem);
        order.setQuantity(quantity);

        return service.saveOrder(order);
    }
    @PostMapping
    public FoodOrder createOrder(@RequestBody FoodOrder order) {
        return service.saveOrder(order);
    }
}