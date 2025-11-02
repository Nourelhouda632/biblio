package com.example.biblio.repository;

import com.example.biblio.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    // Exemple : récupérer tous les emprunts d’un membre donné
    java.util.List<Loan> findByMemberId(Long memberId);
}
