package com.example.daegebe.domain.profile.presentation;


import com.example.daegebe.domain.profile.presentation.dto.response.GetProfileRespones;
import com.example.daegebe.domain.profile.service.GetProfileService;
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

    @GetMapping("/{id}")
    public GetProfileRespones getProfile(
            @PathVariable Long id){

        return getProfileService.getProfile(id);
    }
}
