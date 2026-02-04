package com.helloworld.service.impl;

import com.helloworld.dto.PostDto;
import com.helloworld.entity.Post;
import com.helloworld.mapper.PostMapper;
import com.helloworld.repository.PostRepository;
import com.helloworld.service.PostService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
public class PostServiceImpl implements PostService {


    @Autowired
    private PostRepository postRepository;


    @Override
    public List<PostDto> getAllPosts() {
        List<Post> posts = postRepository.findAll();

        List<PostDto> postDtos = posts.stream().map(PostMapper::maptoPostDto).collect(Collectors.toList());

        log.info("postDtos :: " + postDtos);
        return postDtos;
    }

    @Override
    public void createPost(PostDto postDto) {
        Post post = PostMapper.mapToPostEntity(postDto);
        postRepository.save(post);

    }

    @Override
    public PostDto findPostById(Long postId) {
        Post post = postRepository.findById(postId).get();
        PostDto postDto = PostMapper.maptoPostDto(post);
        return postDto;
    }

    @Override
    public void updatePost(PostDto postDto) {
        Post post = PostMapper.mapToPostEntity(postDto);
        postRepository.save(post);
    }

    @Override
    public void deletePostById(Long postId) {
        postRepository.deleteById(postId);
    }

    @Override
    public PostDto findPostByUrl(String postUrl) {
        Post post = postRepository.findByUrl(postUrl).get();
        return PostMapper.maptoPostDto(post);
    }

    @Override
    public List<PostDto> searchPostsByQuery(String query) {
        List<Post> posts = postRepository.searchPostsByQuery(query);
        System.out.println("search for " + query + " is :: " + posts);
        return posts.stream().map(PostMapper::maptoPostDto).collect(Collectors.toList());
    }
}
