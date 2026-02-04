package com.helloworld.service;

import com.helloworld.dto.PostDto;

import java.util.List;

public interface PostService {

    List<PostDto> getAllPosts();

    void createPost(PostDto postDto);

    PostDto findPostById(Long postId);

    void updatePost(PostDto postDto);

    void deletePostById(Long postId);

    PostDto findPostByUrl(String postUrl);

    List<PostDto> searchPostsByQuery(String query);

}
