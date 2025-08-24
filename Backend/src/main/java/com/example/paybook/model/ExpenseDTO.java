package com.example.paybook.model;

public record ExpenseDTO(Long id, String title, String description, double amount, String currency, double exchangeRate, String paymentType, String createdDate) {
}
