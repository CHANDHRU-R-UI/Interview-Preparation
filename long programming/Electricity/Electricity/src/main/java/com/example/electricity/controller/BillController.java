package com.example.electricity.controller;
import com.example.electricity.model.Bill;
import com.example.electricity.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/bill")
public class BillController {
    @Autowired
    private BillService service;
    @PostMapping("/generate")
    public Bill generate(@RequestBody Bill bill) {
        return service.generateBill(bill);
    }
}