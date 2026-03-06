package com.lamin.taskapi.dto;

import jakarta.validation.constraints.Size;

public record TaskUpdateRequest(
        @Size(max = 120, message = "title max length is 120")
        String title,
        Boolean done
) {}