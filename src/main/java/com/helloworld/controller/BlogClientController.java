package com.helloworld.controller;


import com.helloworld.dto.CommentDto;
import com.helloworld.dto.PostDto;
import com.helloworld.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BlogClientController {

    @Autowired
    private PostService postService;

    @GetMapping("/")
    public String viewBlogPosts(Model model) {
        List<PostDto> postDtoList = postService.getAllPosts();
        model.addAttribute("blogPosts", postDtoList);
        return "blog/blogPosts.html";
    }

    @GetMapping("/post/{postUrl}")
    public String showPost(@PathVariable("postUrl") String url, Model model) {
        PostDto postDto = postService.findPostByUrl(url);
        CommentDto commentDto = new CommentDto();
        model.addAttribute("post", postDto);
        model.addAttribute("comment", commentDto);
        return "blog/blogPost.html";
    }

    @GetMapping("/page/search")
    public String searchPosts(@RequestParam("query") String query, Model model) {
        List<PostDto> postDtoList = postService.searchPostsByQuery(query);
        model.addAttribute("blogPosts", postDtoList);
        return "blog/blogPosts.html";
    }
}
