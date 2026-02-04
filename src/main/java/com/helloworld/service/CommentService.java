package com.helloworld.service;

import com.helloworld.dto.CommentDto;

import java.util.List;

public interface CommentService {

    void createComment(String postUrl, CommentDto commentDto);

    List<CommentDto> getAllComments();

    void deleteComment(Long commentId);
}
