package com.aanchal.Ancilar_Backend_Task.services;

import com.aanchal.Ancilar_Backend_Task.entity.Post;
import com.aanchal.Ancilar_Backend_Task.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostImp implements PostService{

    @Autowired
    public PostRepository ps;


    @Override
    public Post createPost(Post post) {
        return ps.save(post);

    }

    @Override
    public List<Post> getAllPosts() {
        return ps.findAll();
    }

    @Override
    public Optional<Post> updatePost(String id , String title , String content) {

        Optional<Post> post = ps.findById(id);

        if (title != null) post.setTitle(title);
        if (content != null) post.setContent(content);


        return post;
    }

    @Override
    public void delete(String id) {
        ps.deleteById(id);
    }
}
