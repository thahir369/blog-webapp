package com.helloworld.service.impl;

import com.helloworld.dto.CommentDto;
import com.helloworld.entity.Comment;
import com.helloworld.entity.Post;
import com.helloworld.mapper.CommentMapper;
import com.helloworld.repository.CommentRepository;
import com.helloworld.repository.PostRepository;
import com.helloworld.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public void createComment(String postUrl, CommentDto commentDto) {
        Post post = postRepository.findByUrl(postUrl).get();
        Comment comment = CommentMapper.mapToCommentEntity(commentDto);
        comment.setPost(post);
        commentRepository.save(comment);
    }

    @Override
    public List<CommentDto> getAllComments() {
        List<Comment> comments = commentRepository.findAll();
        List<CommentDto> commentDtos = comments.stream().map(CommentMapper::mapToCommentDto).collect(Collectors.toList());
        System.out.println();
        return commentDtos;
    }

    @Override
    public void deleteComment(Long commentId) {
        commentRepository.deleteById(commentId);
    }
}
