package com.example.daege.domain.user.domain;

import com.example.daege.domain.board.domain.enums.Major;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @Column(nullable = false)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String nickname;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<Major> majors = new ArrayList<>();

    public void updateMyPage(
            String name,
            String nickname,
            List<Major> majors
    ) {
        this.name = name;
        this.nickname = nickname;
        this.majors = majors;
    }
}