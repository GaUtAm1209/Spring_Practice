package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
