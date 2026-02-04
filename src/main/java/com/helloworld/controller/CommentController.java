package com.helloworld.controller;


import com.helloworld.dto.CommentDto;
import com.helloworld.dto.PostDto;
import com.helloworld.service.CommentService;
import com.helloworld.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private PostService postService;

    @PostMapping("{postUrl}/comments")
    public String submitComment(@PathVariable("postUrl") String postUrl,
                                @Valid @ModelAttribute("comment") CommentDto comment,
                                BindingResult bindingResult, Model model) {
        PostDto postDto = postService.findPostByUrl(postUrl);
        model.addAttribute("post", postDto);
        if (bindingResult.hasErrors()) {
            model.addAttribute("comment", comment);
            return "blog/blogpost";
        }
        commentService.createComment(postUrl, comment);
        return "redirect:/post/"+postUrl;
    }
}
