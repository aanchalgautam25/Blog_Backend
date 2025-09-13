package com.aanchal.Ancilar_Backend_Task.repository;

import com.aanchal.Ancilar_Backend_Task.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post,String> {
}
