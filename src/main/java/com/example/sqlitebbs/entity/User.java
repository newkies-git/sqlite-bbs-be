package com.example.sqlitebbs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User {

    @Id
    private String email;

    @Column(nullable = false)
    private String password;

    @Builder.Default
    @Column(nullable = false)
    private Integer lvl = 1; // Default level 1

    private String nickname;

    // Helper to check if user is admin
    public boolean isAdmin() {
        return lvl != null && lvl >= 9;
    }

    // Helper to check if user can write
    public boolean canWrite() {
        return lvl != null && lvl >= 2;
    }
}
