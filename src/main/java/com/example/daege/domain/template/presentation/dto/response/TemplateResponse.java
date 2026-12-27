package com.example.daege.domain.template.presentation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TemplateResponse {
    private Long id;
    private String title;
    private String content;
}
