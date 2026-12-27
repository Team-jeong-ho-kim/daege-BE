package com.example.daege.domain.template.presentation;

import com.example.daege.domain.template.presentation.dto.request.CreateTemplateRequest;
import com.example.daege.domain.template.service.CreateTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/templates")
public class TemplateController {

    private final CreateTemplateService createTemplateService;

    @PostMapping
    public void createTemplate(
            @RequestBody CreateTemplateRequest request
            ){
        createTemplateService.createTemplate(request);
    }
}
