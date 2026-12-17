package com.example.daegebe.domain.profile.presentation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@AllArgsConstructor
public class GetProfileRespones {
    private Long id;
    private String name;
    private String posts;
    private String major;
}
