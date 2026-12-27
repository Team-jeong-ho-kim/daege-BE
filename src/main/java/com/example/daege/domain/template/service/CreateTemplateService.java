package com.example.daege.domain.template.service;

import com.example.daege.domain.template.domain.Template;
import com.example.daege.domain.template.domain.repository.TemplateRepository;
import com.example.daege.domain.template.presentation.dto.request.CreateTemplateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateTemplateService {

    private final TemplateRepository templateRepository;

    public void createTemplate(CreateTemplateRequest request){
        Template template = new Template(
                request.getTitle(),
                request.getContent()
        );
        templateRepository.save(template);
    }
}
