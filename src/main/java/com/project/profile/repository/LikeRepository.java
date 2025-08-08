package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.Like;

public interface LikeRepository extends JpaRepository<Like, Long> {

}
