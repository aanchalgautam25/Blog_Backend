package com.aanchal.Ancilar_Backend_Task.services;

import com.aanchal.Ancilar_Backend_Task.entity.Post;

import java.util.List;
import java.util.Optional;

public interface PostService {

    public Post createPost(Post post);
    public List<Post> getAllPosts();

    Optional<Post> updatePost(String id , String title , String content) ;

    void delete(String id);
}
