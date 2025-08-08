package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
