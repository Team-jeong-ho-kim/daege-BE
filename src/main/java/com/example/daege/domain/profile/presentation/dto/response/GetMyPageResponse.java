package com.example.daege.domain.profile.presentation.dto.response;

import com.example.daege.domain.board.domain.Board;
import com.example.daege.domain.board.domain.enums.Major;
import com.example.daege.domain.template.presentation.dto.response.TemplateResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class GetMyPageResponse {
    private Long id;
    private String name;
    private String nickname;
    private List<Board> posts;
    private List<Major> major;
    private List<TemplateResponse> templates;
}
