package com.example.daege.domain.profile.presentation.dto.response;

import com.example.daege.domain.board.domain.Board;
import com.example.daege.domain.board.domain.enums.Major;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class GetProfileResponse {
    private Long id;
    private String name;
    private List<Board> boards;
    private List<Major> majors;
}