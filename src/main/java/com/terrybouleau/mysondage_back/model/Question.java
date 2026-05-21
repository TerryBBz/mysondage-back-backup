package com.terrybouleau.mysondage_back.model;

import jakarta.persistence.*;

@Entity
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    @Enumerated(EnumType.STRING)
    @ManyToOne(fetch = FetchType.LAZY)
    private Category category;

    // CONSTRUCTORS

    public Question() {
    }

    public Question(Long id, String content, Category category) {
        this.id = id;
        this.content = content;
        this.category = category;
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
