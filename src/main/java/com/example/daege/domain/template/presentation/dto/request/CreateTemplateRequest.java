package com.example.daege.domain.template.presentation.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateTemplateRequest {

    private String title;
    private String content;
}
