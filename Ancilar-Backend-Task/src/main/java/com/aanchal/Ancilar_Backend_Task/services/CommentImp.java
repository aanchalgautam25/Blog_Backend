package com.aanchal.Ancilar_Backend_Task.services;

import com.aanchal.Ancilar_Backend_Task.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class CommentImp implements CommentService{

    @Autowired
    public CommentRepository cs;

    @Override
    public void delete(String id) {
        cs.deleteById(id);

    }
}
