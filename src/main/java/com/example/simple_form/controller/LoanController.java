package com.example.simple_form.controller;

import com.example.simple_form.service.CreditScoreService;
import com.example.simple_form.repo.LoanRepo;
import com.example.simple_form.entity.LoanAppl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoanController {

    @Autowired
    private LoanRepo repo;

    @Autowired
    private Environment env;

    @Autowired
    private CreditScoreService service;

    @GetMapping("/loan/apply")
    public String showForm(Model model){
        model.addAttribute("loanApplication", new LoanAppl());
        model.addAttribute("activeProfile",String.join(",",env.getActiveProfiles()));
        return "loan-form";
    }

    @PostMapping("/loan/apply")
    public String submitForm(@ModelAttribute LoanAppl loanAppl, Model model){
        if(loanAppl.getNationalId()!=null && String.join(",",env.getActiveProfiles()).contains("prod")){
            int creditScore = service.getCreditScore(loanAppl.getNationalId());
            model.addAttribute("creditScore",creditScore);
        }
        repo.save(loanAppl);
        model.addAttribute("message","Loan Application submitted successfully");
        return "loan-success";
    }


}
