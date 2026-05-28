package com.terrybouleau.mysondage_back.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le contenu est obligatoire")
    @Size(min = 5, max = 200, message = "La question doit faire entre 5 et 200 caractères")
    private String content;

    // CONSTRUCTORS

    public Question() {
    }

    public Question(Long id, String content) {
        this.id = id;
        this.content = content;
    }

    // GETTERS AND SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
