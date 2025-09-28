package com.example.simple_form.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Templates")
@Data
public class Template {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    private String templateName;

    @Lob
    private String content;
}
