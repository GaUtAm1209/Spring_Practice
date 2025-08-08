package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.DeletedPost;


public interface DeletedPostRepository extends JpaRepository<DeletedPost, Long> {

}
