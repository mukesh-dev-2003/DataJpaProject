package com.mukesh.demo.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="course")
@NoArgsConstructor
@RequiredArgsConstructor
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "course_id")
	private Integer courseId;
    @NonNull
    @Column(name = "course_name")
	private String courseName;
    @NonNull
    @Column(name = "instructor")
	private String instructor;
    @NonNull
    @Column(name = "fee")
	private Double fee;
    @NonNull
    @Column(name = "duration")
	private Integer duration;
    @NonNull
    @Column(name = "available")
    private Boolean available;

}
