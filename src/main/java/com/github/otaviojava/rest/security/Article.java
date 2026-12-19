package com.github.otaviojava.rest.security;

import jakarta.nosql.Column;
import jakarta.nosql.Entity;
import jakarta.nosql.Id;

@Entity
public record Article(
        @Id String id,
        @Column String title,
        @Column String content
) {
}