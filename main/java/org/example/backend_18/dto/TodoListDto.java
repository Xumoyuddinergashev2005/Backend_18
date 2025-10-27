package org.example.backend_18.dto;


import lombok.Builder;

@Builder
public record TodoListDto(String title, String description, Long id) {
}
