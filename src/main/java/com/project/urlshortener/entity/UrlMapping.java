package com.project.urlshortener.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class UrlMapping {
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;
    String shortUrl;
    String originalUrl;
}
