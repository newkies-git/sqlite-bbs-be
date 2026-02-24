package com.example.sqlitebbs.controller;

import com.example.sqlitebbs.entity.Post;
import com.example.sqlitebbs.entity.PostGroup;
import com.example.sqlitebbs.entity.User;
import com.example.sqlitebbs.repository.UserRepository;
import com.example.sqlitebbs.service.AuthService;
import com.example.sqlitebbs.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class BbsController {

    private final PostService postService;
    private final AuthService authService;
    private final UserRepository userRepository;

    @QueryMapping
    public List<Post> posts(@Argument int page, @Argument int size) {
        return postService.getPosts(page, size);
    }

    @QueryMapping
    public List<Post> importantPosts() {
        return postService.getImportantPosts();
    }

    @QueryMapping
    public List<PostGroup> groups() {
        return postService.getGroups();
    }

    @QueryMapping
    public User me() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        if ("anonymousUser".equals(email))
            return null;
        return userRepository.findById(email).orElse(null);
    }

    @MutationMapping
    public Post createPost(@Argument Map<String, Object> input) {
        String title = (String) input.get("title");
        String content = (String) input.get("content");
        Long groupId = input.get("groupId") != null ? Long.valueOf(input.get("groupId").toString()) : null;
        Integer visibilityLvl = (Integer) input.get("visibilityLvl");
        Boolean isImportant = (Boolean) input.get("isImportant");

        return postService.createPost(title, content, groupId, visibilityLvl, isImportant);
    }

    @MutationMapping
    public User signup(@Argument String email, @Argument String password, @Argument String nickname) {
        return authService.signup(email, password, nickname);
    }

    @MutationMapping
    public String login(@Argument String email, @Argument String password) {
        return authService.login(email, password);
    }
}
