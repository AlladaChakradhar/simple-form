package com.example.simple_form.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Application")
@Data
public class LoanAppl {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
    private String applicantName;
    private String email;
    private Double loanAmount;
    private String loanPurpose;

    private String nationalId;




}
