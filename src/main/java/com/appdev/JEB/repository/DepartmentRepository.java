package com.appdev.JEB.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.appdev.JEB.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
