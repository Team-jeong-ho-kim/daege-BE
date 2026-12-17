package com.example.daegebe.domain.profile.presentation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetMyPageRespones {
    private Long id;
    private String name;
    private String nickname;
    private String posts;
    private String major;
    private String templates;
}
