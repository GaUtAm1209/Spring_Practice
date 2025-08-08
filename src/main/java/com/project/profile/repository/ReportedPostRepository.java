package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.ReportedPost;

public interface ReportedPostRepository extends JpaRepository<ReportedPost, Long> {

}
