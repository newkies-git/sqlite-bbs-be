package com.example.sqlitebbs.config;

import com.example.sqlitebbs.entity.PostGroup;
import com.example.sqlitebbs.repository.PostGroupRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(PostGroupRepository groupRepository) {
        return args -> {
            if (groupRepository.count() == 0) {
                groupRepository.save(PostGroup.builder()
                        .name("General")
                        .description("General discussion group")
                        .build());
            }
        };
    }
}
