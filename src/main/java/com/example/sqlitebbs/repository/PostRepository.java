package com.example.sqlitebbs.repository;

import com.example.sqlitebbs.entity.Post;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // Find top 3 important posts ordered by latest
    List<Post> findTop3ByIsImportantTrueOrderByCreatedAtDesc();

    // Find normal posts ordered by latest (excluding important if needed, but
    // usually we just merge)
    List<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);

    // Visibility filtering will be handled in service layer or via custom query
    @Query("SELECT p FROM Post p WHERE p.visibilityLvl <= :userLvl ORDER BY p.isImportant DESC, p.createdAt DESC")
    List<Post> findAllVisible(Integer userLvl, Pageable pageable);
}
