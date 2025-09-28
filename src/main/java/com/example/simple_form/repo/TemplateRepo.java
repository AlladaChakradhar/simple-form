package com.example.simple_form.repo;

import com.example.simple_form.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TemplateRepo extends JpaRepository<Template,Long> {
    Optional<Template> findByTemplateName(String name);


}
