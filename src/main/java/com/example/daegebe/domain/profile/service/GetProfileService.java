package com.example.daegebe.domain.profile.service;

import com.example.daegebe.domain.profile.domain.entity.Profile;
import com.example.daegebe.domain.profile.domain.repository.ProfileRepository;
import com.example.daegebe.domain.profile.presentation.dto.response.GetProfileRespones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetProfileService {
    private final ProfileRepository profileRepository;

    @Transactional(readOnly = true)
    public GetProfileRespones getProfile(Long id){

        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        return new GetProfileRespones(
                profile.getId(),
                profile.getName(),
                profile.getPosts(),
                profile.getMajor()
        );
    }
}
