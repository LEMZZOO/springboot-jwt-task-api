package com.lamin.taskapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
        @NotBlank(message = "title is required")
        @Size(max = 120, message = "title max length is 120")
        String title
) {}