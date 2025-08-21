package com.manish.map;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Service
public class CourseService {

    private static final Logger logger = Logger.getLogger(CourseService.class.getName());
    private List<Course> courseList = new ArrayList<>();

    @Tool(name = "getAllCourses", description = "Fetches all available courses")
    public  List<Course> getAllCourses() {
        logger.info("Fetching all courses");
        return courseList;
    }

    @Tool(name = "getCourseByName", description = "Fetches a course by its name")
    public Course getCourseByName(String name) {
        logger.info("Fetching course by name: " + name);
        return courseList.stream()
                .filter(course -> course.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + name));
    }
    @PostConstruct
    public void init(){
        courseList.addAll( List.of(
                new Course("Java", "https://www.youtube.com/watch?v=8cm1x4bC610"),
                new Course("Spring Boot", "https://www.youtube.com/watch?v=vtPkZShrvXQ"),
                new Course("Microservices", "https://www.youtube.com/watch?v=1r2t3a4b5c6"),
                new Course("Docker", "https://www.youtube.com/watch?v=YFl2mCHdv24")
        ));
    }
}
