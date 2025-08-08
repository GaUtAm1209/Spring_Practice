package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {

}
