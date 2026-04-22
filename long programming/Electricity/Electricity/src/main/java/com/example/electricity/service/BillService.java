package com.example.electricity.service;
import com.example.electricity.model.Bill;
import com.example.electricity.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class BillService {
    @Autowired
    private BillRepository repo;
    public Bill generateBill(Bill bill) {
        int units = bill.getUnits();
        double amount = 0;
        if (units > 300) {
            amount += (units - 300) * 6;
            units = 300;
        }
        if (units > 200) {
            amount += (units - 200) * 4;
            units = 200;
        }
        if (units > 100) {
            amount += (units - 100) * 2.5;
            units = 100;
        }
        amount += units * 1.5;
        bill.setAmount(amount);
        return repo.save(bill);
    }
}