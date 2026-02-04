package com.helloworld.bootstrap;

import com.helloworld.entity.Post;
import com.helloworld.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {

    @Autowired
    private PostRepository postRepository;

    @Override
    public void run(String... args) {
        int i = 0;
        while (i < 1) {
            postRepository.save(Post.builder().title("python")
                    .url("uses-of-python")
                    .shortDescription("uses of python")
                    .content("python is used for ML, web scraping").build());
            i++;
        }
    }
}
