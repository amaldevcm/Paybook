package com.example.paybook.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.paybook.model.Expense;
import com.example.paybook.model.ExpenseDTO;
import com.example.paybook.repository.ExpenseRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService{
    private final ExpenseRepository expenseRepo;

    public ExpenseServiceImpl(ExpenseRepository expRepo) {
        this.expenseRepo = expRepo;
    }

    @Override
    public List<ExpenseDTO> getAllExpenses() {
        return expenseRepo.findAll().stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
    }

    @Override
    public Optional<ExpenseDTO> getExpenseById(Long id) {
        return expenseRepo.findById(id).map(this::convertToDTO);
    }

    @Override
    public ExpenseDTO saveExpense(ExpenseDTO expenseDTO) {
        Expense expense = convertToEntity(expenseDTO);
        Expense newExpense = expenseRepo.save(expense);
        return convertToDTO(newExpense);
    }

    @Override
    public ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO) {
        Expense expense = expenseRepo.findById(id).orElseThrow();
        expense.setTitle(expenseDTO.title());
        expense.setDescription(expenseDTO.description());
        expense.setAmount(expenseDTO.amount());
        expense.setCurrency(expenseDTO.currency());
        expense.setExchangeRate(expenseDTO.exchangeRate());
        expense.setPaymentType(expenseDTO.paymentType());
        expense.setCreatedDate(expenseDTO.createdDate());
        
        Expense updatedData = expenseRepo.save(expense);
        return convertToDTO(updatedData);
    }

    @Override
    public void deleteExpense(Long id) {
        expenseRepo.deleteById(id);
    }

    private ExpenseDTO convertToDTO(Expense expense) {
        return new ExpenseDTO(expense.getId(), expense.getTitle(), expense.getDescription(), 
                    expense.getAmount(), expense.getCurrency(), expense.getExchangeRate(), 
                    expense.getPaymentType(), expense.getCreatedDate());
    }

    private Expense convertToEntity(ExpenseDTO expenseDTO) {
        Expense expense = new Expense();
        expense.setTitle(expenseDTO.title());
        expense.setDescription(expenseDTO.description());
        expense.setAmount(expenseDTO.amount());
        expense.setCurrency(expenseDTO.currency());
        expense.setExchangeRate(expenseDTO.exchangeRate());
        expense.setPaymentType(expenseDTO.paymentType());
        expense.setCreatedDate(expenseDTO.createdDate());
        return expense;
    }   
}
