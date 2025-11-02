package com.example.biblio.controller;

import com.example.biblio.entity.Loan;
import com.example.biblio.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping
    public List<Loan> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Loan create(@RequestBody Loan loan) {
        return service.create(loan);
    }

    @GetMapping("/{id}")
    public Loan getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Loan update(@PathVariable Long id, @RequestBody Loan loan) {
        return service.update(id, loan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
