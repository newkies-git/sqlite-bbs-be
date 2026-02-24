package com.example.sqlitebbs.service;

import com.example.sqlitebbs.entity.Post;
import com.example.sqlitebbs.entity.PostGroup;
import com.example.sqlitebbs.entity.User;
import com.example.sqlitebbs.repository.PostGroupRepository;
import com.example.sqlitebbs.repository.PostRepository;
import com.example.sqlitebbs.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final PostGroupRepository groupRepository;
    private final UserRepository userRepository;

    public List<Post> getPosts(int page, int size) {
        User currentUser = getCurrentUser();
        int userLvl = currentUser != null ? currentUser.getLvl() : 0;

        // Custom logic: important posts first (max 3), then the rest
        // We can either do this via a single query or manual merge
        return postRepository.findAllVisible(userLvl, PageRequest.of(page, size));
    }

    public List<Post> getImportantPosts() {
        return postRepository.findTop3ByIsImportantTrueOrderByCreatedAtDesc();
    }

    @Transactional
    public Post createPost(String title, String content, Long groupId, Integer visibilityLvl, Boolean isImportant) {
        User author = getCurrentUser();
        if (author == null || author.getLvl() < 2) {
            throw new RuntimeException("Permission denied (lvl < 2)");
        }

        PostGroup group = null;
        if (groupId != null) {
            group = groupRepository.findById(groupId).orElse(null);
        }

        Post post = Post.builder()
                .title(title)
                .content(content)
                .author(author)
                .group(group)
                .visibilityLvl(visibilityLvl != null ? visibilityLvl : 0)
                .isImportant(isImportant != null ? isImportant : false)
                .build();

        return postRepository.save(post);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        if ("anonymousUser".equals(email))
            return null;
        return userRepository.findById(email).orElse(null);
    }

    public List<PostGroup> getGroups() {
        return groupRepository.findAll();
    }
}
