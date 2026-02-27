package com.mukesh.demo.runner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mukesh.demo.entity.Course;
import com.mukesh.demo.layer.CourseService;

@Component
public class CourseApplication implements CommandLineRunner {

	@Autowired
	private CourseService service;

	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("===== Online Course Enrollment System =====");
			System.out.println("1. Add Course");
			System.out.println("2. Add Multiple Courses");
			System.out.println("3. Get Course By ID");
			System.out.println("4. Get All Courses");
			System.out.println("5. Update Course Fee");
			System.out.println("6. Delete Course By ID");
			System.out.println("7. Exit");

			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				Course c1 = new Course("Java", "Mukesh", 5000.0, 60, true);
				service.addCourse(c1);
				break;

			case 2:
				Course c2 = new Course("Spring Boot", "Ajay", 6000.0, 45, true);
				Course c3 = new Course("SQL", "Ravi", 3000.0, 30, true);

				List<Course> courseList = new ArrayList<>();
				courseList.add(c2);
				courseList.add(c3);

				service.addCourse(courseList);
				break;

			case 3:
				service.getCourseById(1);
				break;

			case 4:
				service.getAllCourse();
				break;

			case 5:
				service.updateCourseFee(1, 5500.0);
				break;

			case 6:
				service.deleteById(1);
				break;

			case 7:
				System.out.println("Exiting Application...");
				System.exit(0);
				break;

			default:
				System.out.println("Invalid Choice");
			}

		}
	}

}
