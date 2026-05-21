package com.terrybouleau.mysondage_back.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

public class Role {
    @Id
    @GeneratedValue
    private Long id;
}
