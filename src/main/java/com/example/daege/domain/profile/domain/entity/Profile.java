package com.example.daege.domain.profile.domain.entity;

import com.example.daege.domain.template.domain.Template;
import com.example.daege.domain.user.domain.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Profile(User user) {
        this.user = user;
    }

    @OneToMany(mappedBy = "profile", fetch = FetchType.LAZY)
    private List<Template> templates;
}