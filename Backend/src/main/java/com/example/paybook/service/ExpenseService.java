package com.example.paybook.service;

import com.example.paybook.model.ExpenseDTO;
import java.util.List;
import java.util.Optional;

public interface ExpenseService {
    List<ExpenseDTO> getAllExpenses();
    Optional<ExpenseDTO> getExpenseById(Long id);
    ExpenseDTO saveExpense(ExpenseDTO expenseDTO);
    ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO);
    void deleteExpense(Long id);
}
