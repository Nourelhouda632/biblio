package com.example.biblio.repository;

import com.example.biblio.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    // Exemple : méthode personnalisée pour chercher par email
    Member findByEmailIgnoreCase(String email);
}
