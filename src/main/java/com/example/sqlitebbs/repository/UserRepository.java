package com.example.sqlitebbs.repository;

import com.example.sqlitebbs.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
