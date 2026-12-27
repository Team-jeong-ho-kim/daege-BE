package com.example.daege.domain.profile.service;

import com.example.daege.domain.profile.domain.entity.Profile;
import com.example.daege.domain.profile.domain.repository.ProfileRepository;
import com.example.daege.domain.profile.presentation.dto.request.UpdateMyPageRequest;
import com.example.daege.domain.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UpdateMyPageService {

    private final ProfileRepository profileRepository;

    public void updateMyPage(Long id, UpdateMyPageRequest request){
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("사용자를 찾을 수 없습니다."));

        User user = profile.getUser();

        user.updateMyPage(
                request.getName(),
                request.getNickname(),
                request.getMajors()
        );
    }
}
