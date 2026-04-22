package com.example.electricity.model;
import jakarta.persistence.*;
@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private int units;
    private double amount;
    public String getCustomerName() { return customerName; }
    public int getUnits() { return units; }
    public double getAmount() { return amount; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setUnits(int units) { this.units = units; }
    public void setAmount(double amount) { this.amount = amount; }
}
