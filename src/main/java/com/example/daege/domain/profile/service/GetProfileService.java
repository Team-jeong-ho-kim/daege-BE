package com.example.daege.domain.profile.service;

import com.example.daege.domain.board.domain.Board;
import com.example.daege.domain.profile.domain.entity.Profile;
import com.example.daege.domain.profile.domain.repository.ProfileRepository;
import com.example.daege.domain.profile.presentation.dto.response.GetProfileResponse;
import com.example.daege.domain.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.daege.domain.board.domain.repository.BoardRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetProfileService {
    private final ProfileRepository profileRepository;
    private final BoardRepository boardRepository;

    @Transactional(readOnly = true)
    public GetProfileResponse getProfile(Long id){

        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        User user = profile.getUser();

        List<Board> boards = boardRepository.findAllByUserId(user.getId());

        return new GetProfileResponse(
                user.getId(),
                user.getName(),
                boards,
                user.getMajors()
        );
    }
}
