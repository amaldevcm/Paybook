package com.example.paybook.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paybook.model.ExpenseDTO;
import com.example.paybook.service.ExpenseService;




@RestController
@RequestMapping("/api")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService service) {
        this.expenseService = service;
    }

    @GetMapping("/expenses")
    public List<ExpenseDTO> getAllExpenses() {
        return this.expenseService.getAllExpenses();
    }

    @PostMapping("/newExpense")
    public ExpenseDTO createExpense(@RequestBody ExpenseDTO expensedDTO) {
        return expenseService.saveExpense(expensedDTO);
    }

    @PutMapping("/updateExpense/{id}")
    public ResponseEntity<ExpenseDTO> updateExpense(@PathVariable Long id, @RequestBody ExpenseDTO expenseDto) {
        try {
            ExpenseDTO updatedData = expenseService.updateExpense(id, expenseDto);
            return ResponseEntity.ok(updatedData);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
