package com.aanchal.Ancilar_Backend_Task.controllers;

import com.aanchal.Ancilar_Backend_Task.entity.Post;
import com.aanchal.Ancilar_Backend_Task.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PostController {

    @Autowired
    public PostService postService;

    @PostMapping("/Posts")
    public Post createPost(@RequestBody Post post)
    {
        return postService.createPost(post);

    }

    @GetMapping("/posts")
    public List<Post> getAllPosts()
    {

        return postService.getAllPosts();
    }

    @PutMapping("/Posts/{id}")
    public Optional<Post> updatePost(@PathVariable String id , @RequestBody String title , @RequestBody String content)
    {
        return postService.updatePost(id,title,content);
    }

    @DeleteMapping("/Posts/{id}")
    public void deletePost(@PathVariable Long id) {
        return postService.delete(id);
    }





}
