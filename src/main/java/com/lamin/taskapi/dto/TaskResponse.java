package com.lamin.taskapi.dto;

public record TaskResponse(
        Long id,
        String title,
        boolean done
) {}