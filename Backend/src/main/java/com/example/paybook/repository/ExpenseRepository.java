package com.example.paybook.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.paybook.model.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

}
