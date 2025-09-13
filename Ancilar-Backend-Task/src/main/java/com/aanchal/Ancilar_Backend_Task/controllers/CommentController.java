package com.aanchal.Ancilar_Backend_Task.controllers;


import com.aanchal.Ancilar_Backend_Task.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommentController {

    @Autowired
    public CommentService commentService;

    @DeleteMapping("/Comment/{id}")
            public void deleteComment(@PathVariable String id )
    {
             commentService.delete(id);
    }

}
