package com.project.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.profile.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
