package com.example.biblio.service;

import com.example.biblio.entity.Loan;
import com.example.biblio.exception.ResourceNotFoundException;
import com.example.biblio.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository repo;

    public LoanService(LoanRepository repo) {
        this.repo = repo;
    }

    public List<Loan> getAll() {
        return repo.findAll();
    }

    public Loan getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Emprunt non trouvé"));
    }

    public Loan create(Loan loan) {
        return repo.save(loan);
    }

    public Loan update(Long id, Loan loan) {
        Loan existing = getById(id);
        existing.setBook(loan.getBook());
        existing.setMember(loan.getMember());
        existing.setReturnDate(loan.getReturnDate());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
