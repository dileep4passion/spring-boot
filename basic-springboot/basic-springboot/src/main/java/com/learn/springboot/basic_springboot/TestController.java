package com.learn.springboot.basic_springboot;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TestController {
	
	@RequestMapping("/courses")
	public List<Course> retrieveAllCourses() {
		return Arrays.asList(
				new Course(1, "Learn AWS", "UDemy"),
				new Course(2, "Learn DevOps", "Coursera"),
				new Course(3, "Learn Azure", "Microsoft"),
				new Course(4, "Learn GCP", "Google")
				
				);
	}
	
}
