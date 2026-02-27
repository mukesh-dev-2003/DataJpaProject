package com.mukesh.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mukesh.demo.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
