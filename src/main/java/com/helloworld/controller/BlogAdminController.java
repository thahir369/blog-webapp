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
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BlogAdminController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @GetMapping("/admin/posts")
    public String getAllPosts(Model model) {
        List<PostDto> postDtoList = postService.getAllPosts();
        model.addAttribute("posts", postDtoList);
        return "admin/posts";
    }


    @GetMapping("/admin/posts/newpost")
    public String createNewPost(Model model) {
        PostDto postDto = new PostDto();
        model.addAttribute("createPost", postDto);
        return "admin/createPostTemplate";
    }

    //handler method to display all comments
    @GetMapping("/admin/posts/comments")
    public String showAllComments(Model model) {
        List<CommentDto> commentDtos = commentService.getAllComments();
        model.addAttribute("comments", commentDtos);
        return "admin/Comments";
    }

    //handler method to delete comment
    @GetMapping("/admin/posts/comments/{commentId}/delete")
    public String deleteComment(@PathVariable Long commentId){
        commentService.deleteComment(commentId);
        return "redirect:/admin/posts/comments";
    }

    @PostMapping("/admin/posts")
    public String submitNewPost(@Valid @ModelAttribute("createPost") PostDto postDto,
                                BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("createPost", postDto);
            return "admin/createPostTemplate";
        }
        postDto.setUrl(getUrl(postDto.getTitle()));
        postService.createPost(postDto);
        return "redirect:/admin/posts";
    }

    @GetMapping("/admin/posts/{postId}/edit")
    public String editPost(@PathVariable("postId") Long postId, Model model) {
        PostDto postDto = postService.findPostById(postId);
        model.addAttribute("post", postDto);
        return "admin/editPost";
    }

    @PostMapping("/admin/posts/{postId}")
    public String updatePost(@PathVariable("postId") Long postId,
                             @Valid @ModelAttribute("post") PostDto postDto,
                             BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println("---1");
            model.addAttribute("post", postDto);
            return "admin/editPost";
        }
        System.out.println("---2");
        postDto.setId(postId);
        postService.updatePost(postDto);
        return "redirect:/admin/posts";
    }

    @GetMapping("/admin/posts/{postId}/delete")
    public String deletePost(@PathVariable("postId") Long postId) {
        postService.deletePostById(postId);
        return "redirect:/admin/posts";
    }

    @GetMapping("/admin/posts/{postUrl}/view")
    public String viewPost(@PathVariable("postUrl") String postUrl, Model model) {
        PostDto postDto = postService.findPostByUrl(postUrl);
        model.addAttribute("post", postDto);
        return "admin/viewPost";
    }

    @GetMapping("/admin/posts/search")
    public String searchPosts(@RequestParam("query") String query, Model model) {
        List<PostDto> postDtoList = postService.searchPostsByQuery(query);
        model.addAttribute("posts", postDtoList);
        return "admin/posts";
    }

    public static String getUrl(String postTitle) {
        String title = postTitle.trim().toLowerCase();
        String url = title.replaceAll("\\s+", "-");
        url = url.replaceAll("[^A-Za-z0-9]", "-");
        System.out.println("url is :: " + url);
        return url;
    }
}
