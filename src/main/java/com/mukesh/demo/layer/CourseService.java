package com.mukesh.demo.layer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mukesh.demo.entity.Course;
import com.mukesh.demo.repo.CourseRepository;

@Service
public class CourseService {
	
	@Autowired
	private CourseRepository repository;
	
	//Add a single course
	public void addCourse(Course course)
	{
		repository.save(course);
		System.out.println("Course saved successfully ");
	}
	
	//Add multiple courses
	
	public void addCourse(List<Course>courses)
	{
		repository.saveAll(courses);
		System.out.println("Multiple courses saved");
	}
	
	// Fetch course by ID
	public void getCourseById(Integer id)
	{
		Optional<Course> course = repository.findById(id);
		System.out.println("Course found by ID "+course);
	}
	
	//Fetch all courses
	public void getAllCourse() {
		repository.findAll().forEach(System.out::println);
		System.out.println("All courses displayed  ");
	}
	
	// Fetch selected courses
	public void getSelected(List<Integer>ids) {
		repository.findAllById(ids).forEach(System.out::println);
		System.out.println("Selected courses displayed ");
	}
	
	// Display total course count
	public void countCourse()
	{
		System.out.println("Total courses count:"+repository.count());
		
	}
	
	// Verify course existence
	public void existCourse(Integer id)
	{
		System.out.println("Course exists:"+repository.existsById(id));
	}
	
	// update fee
	 public void updateCourseFee(Integer id, Double fee) {
	        Optional<Course> course = repository.findById(id);
	        if (course.isPresent()) {
	            Course c = course.get();
	            c.setFee(fee);
	            repository.save(c);
	            System.out.println("Course updated");
	        }
	        
	 }
	 
	 // Delete course by ID
    public void deleteById(Integer id)
    {
    	repository.deleteById(id);
    	System.out.println("Course deleted by ID  ");
    }
    
    //Delete course using entity
    
    public void deleteEntity(Course course)
    {
    	repository.delete(course);
    	System.out.println("Delete course using entity");
    }
    
    // Delete multiple courses
    
    public void deleteMultiple(List<Integer>ids) {
    	repository.deleteAllById(ids);
    	System.out.println("Multiple courses deleted ");
    }
    
    // Delete all
    public void deleteAll() {
        repository.deleteAll();
        System.out.println("All courses removed");
    }
			
		

}
