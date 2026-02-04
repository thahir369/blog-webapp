package com.helloworld.mapper;

import com.helloworld.dto.PostDto;
import com.helloworld.entity.Post;

import java.util.stream.Collectors;


public class PostMapper {


    public static PostDto maptoPostDto(Post post) {
        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .url(post.getUrl())
                .content(post.getContent())
                .shortDescription(post.getShortDescription())
                .createdOn(post.getCreatedOn())
                .updatedOn(post.getUpdatedOn())
                .comments(post.getCommentList().stream()
                        .map(CommentMapper::mapToCommentDto).collect(Collectors.toList()))
                .build();
    }

    public static Post mapToPostEntity(PostDto postDto) {
        return Post.builder()
                .id(postDto.getId())
                .title(postDto.getTitle())
                .content(postDto.getContent())
                .url(postDto.getUrl())
                .shortDescription(postDto.getShortDescription())
                .createdOn(postDto.getCreatedOn())
                .updatedOn(postDto.getUpdatedOn())
                .build();
    }
}
