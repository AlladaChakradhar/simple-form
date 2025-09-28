package com.example.simple_form.repo;

import com.example.simple_form.entity.LoanAppl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepo extends JpaRepository<LoanAppl, Long> {

}
