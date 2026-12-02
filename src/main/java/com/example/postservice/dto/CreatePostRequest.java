package com.example.postservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePostRequest(
        @NotBlank String title,
        @NotBlank String content,
        @NotBlank @Email String authorEmail
) {}