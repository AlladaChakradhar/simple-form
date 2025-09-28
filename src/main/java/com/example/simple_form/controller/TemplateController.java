package com.example.simple_form.controller;

import com.example.simple_form.entity.Template;
import com.example.simple_form.repo.TemplateRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TemplateController {

    @Autowired
    private TemplateRepo templateRepo;

    @GetMapping("/template/search")
    public String searchForm(){
        return "template-search";
    }

    @PostMapping("/template/search")
    public String loadForm(@RequestParam("templateName") String templateName, Model model){
        Template template = templateRepo.findByTemplateName(templateName).orElseThrow(() -> new RuntimeException("Template Not found"));
        model.addAttribute("templateContent", template.getContent());
        return "dynamic-template";
    }
}
