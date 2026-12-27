package com.example.daege.domain.profile.service;

import com.example.daege.domain.board.domain.Board;
import com.example.daege.domain.board.domain.repository.BoardRepository;
import com.example.daege.domain.profile.domain.entity.Profile;
import com.example.daege.domain.profile.domain.repository.ProfileRepository;
import com.example.daege.domain.profile.presentation.dto.response.GetMyPageResponse;
import com.example.daege.domain.template.domain.Template;
import com.example.daege.domain.template.presentation.dto.response.TemplateResponse;
import com.example.daege.domain.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMyPageService {
    private final ProfileRepository profileRepository;
    private final BoardRepository boardRepository;

    public GetMyPageResponse getMyPage(Long id){
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("사용자를 찾을 수 없습니다."));

        User user = profile.getUser();
        List<Board> boards = boardRepository.findAllByUserId(user.getId());

        List<Template> templates = profile.getTemplates();

        List<TemplateResponse> templateResponses = templates.stream()
                .map(template -> new TemplateResponse(
                        template.getId(),
                        template.getTitle(),
                        template.getContent()
                ))
                .toList();

        return  new GetMyPageResponse(
                user.getId(),
                user.getName(),
                user.getNickname(),
                boards,
                user.getMajors(),
                templateResponses
        );
    }
}
