package com.example.daege.domain.profile.presentation;


import com.example.daege.domain.profile.presentation.dto.request.UpdateMyPageRequest;
import com.example.daege.domain.profile.presentation.dto.response.GetMyPageResponse;
import com.example.daege.domain.profile.presentation.dto.response.GetProfileResponse;
import com.example.daege.domain.profile.service.GetMyPageService;
import com.example.daege.domain.profile.service.GetProfileService;
import com.example.daege.domain.profile.service.UpdateMyPageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/profile")
public class ProfileController {
    private final GetProfileService getProfileService;
    private final GetMyPageService getMyPageService;
    private final UpdateMyPageService updateMyPageService;

    @GetMapping("/{id}")
    public GetProfileResponse getProfile(
            @PathVariable Long id){

        return getProfileService.getProfile(id);
    }

    @GetMapping
    public GetMyPageResponse getMyPage(){
        return getMyPageService.getMyPage(1L);
    }

    @PatchMapping
    public void updateMyPage(
            @RequestBody UpdateMyPageRequest request
    ){
        updateMyPageService.updateMyPage(1L, request);
    }
}
