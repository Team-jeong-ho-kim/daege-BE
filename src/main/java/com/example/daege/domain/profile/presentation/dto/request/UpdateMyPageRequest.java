package com.example.daege.domain.profile.presentation.dto.request;

import com.example.daege.domain.board.domain.enums.Major;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class UpdateMyPageRequest {
    private String name;
    private String nickname;
    private List<Major> majors;

}
