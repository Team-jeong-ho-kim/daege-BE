package com.example.daege.domain.profile.presentation;


import com.example.daege.domain.profile.presentation.dto.response.GetMyPageRespones;
import com.example.daege.domain.profile.presentation.dto.response.GetProfileResponse;
import com.example.daege.domain.profile.service.GetMyPageService;
import com.example.daege.domain.profile.service.GetProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/profile")
public class ProfileController {
    private final GetProfileService getProfileService;
    private final GetMyPageService getMyPageService;

    @GetMapping("/{id}")
    public GetProfileResponse getProfile(
            @PathVariable Long id){

        return getProfileService.getProfile(id);
    }

    @GetMapping
    public GetMyPageRespones getMyPage(){
        return getMyPageService.getMyPage();
    }
}
