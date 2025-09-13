package com.aanchal.Ancilar_Backend_Task.repository;

import com.aanchal.Ancilar_Backend_Task.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,String> {
}
