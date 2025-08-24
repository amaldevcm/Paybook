package com.example.paybook.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private double amount;
    private String currency;
    private double exchangeRate;
    private String paymentType;
    private String createdDate;

    // Getter & Setter
    public Long getId() { return this.id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return this.title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return this.description; }
    public void setDescription(String desc) { this.description = desc; }

    public double getAmount() { return this.amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return this.currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public double getExchangeRate() { return this.exchangeRate; }
    public void setExchangeRate(double rate) { this.exchangeRate = rate; }

    public String getPaymentType() { return this.paymentType; }
    public void setPaymentType(String payType) { this.paymentType = payType; }

    public String getCreatedDate() { return this.createdDate; }
    public void setCreatedDate(String date) { this.createdDate = date; }
}
