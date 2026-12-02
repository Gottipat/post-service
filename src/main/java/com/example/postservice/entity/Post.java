package com.example.postservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
@Getter @Setter
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    // The ID of the author in User Service
    private Long authorId;

    private Instant createdAt;

    protected Post() {
        // Required by JPA
    }
    public Post(String title, String content, Long authorId) {
        this.title = title;
        this.content = content;
        this.authorId = authorId;
    }
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }

    // In IntelliJ, press Alt+Insert and generate getters and setters.
}