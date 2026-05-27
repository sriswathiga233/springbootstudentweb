package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.Course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CourseController {

    List<Course> courseList = new ArrayList<>();

    public CourseController(){

        courseList.add(new Course("CS101","Java Programming",4));
        courseList.add(new Course("CS102","Python Programming",3));
        courseList.add(new Course("CS103","Database Management",4));
        courseList.add(new Course("CS104","Operating System",3));
        courseList.add(new Course("CS105","Computer Networks",4));
        courseList.add(new Course("CS34","OOPS",4));
    }

    @GetMapping("course")
    public ResponseEntity<Course> getCourse(){

        Course course = new Course("CS101","Java Programming",4);

        return new ResponseEntity<>(course, HttpStatus.OK);
    }

    //http://localhost:8080/courses
    @GetMapping("courses")
    public ResponseEntity<List<Course>> getCourses(){

        return new ResponseEntity<>(courseList,HttpStatus.OK);
    }

    @GetMapping("{courseCode}/{subjectName}/{credits}")
    public ResponseEntity<Course> coursePathVariable(
            @PathVariable("courseCode") String courseCode,
            @PathVariable("subjectName") String subjectName,
            @PathVariable("credits") int credits
    )
    {
        Course course = new Course(courseCode,subjectName,credits);

        return ResponseEntity.ok(course);
    }

    //http://localhost:8080/search?courseCode=CS101
    @GetMapping("search")
    public ResponseEntity<Course> getCourseByRequestParam(
            @RequestParam("courseCode") String courseCode
    ){

        for(Course course : courseList){

            if(course.getCourseCode().equals(courseCode)){
                return ResponseEntity.ok(course);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("createCourse")
    public ResponseEntity<Course> createCourse(@RequestBody Course course){

        courseList.add(course);

        return ResponseEntity.ok(course);
    }

    //http://localhost:8080/updateCourse/CS101
    @PutMapping("updateCourse/{courseCode}")
    public ResponseEntity updateCourse(
            @PathVariable("courseCode") String courseCode,
            @RequestBody Course updatedCourse){

        for(Course course : courseList){

            if(course.getCourseCode().equals(courseCode)){

                course.setSubjectName(updatedCourse.getSubjectName());
                course.setCredits(updatedCourse.getCredits());

                return ResponseEntity.accepted().body("Course updated successfully!");
            }
        }

        return ResponseEntity.accepted().body("Course not found!");
    }

    //http://localhost:8080/deleteCourse/CS101
    @DeleteMapping("deleteCourse/{courseCode}")
    public ResponseEntity deleteCourse(
            @PathVariable("courseCode") String courseCode
    ) {
        for(Course course : courseList){

            if(course.getCourseCode().equals(courseCode)){

                courseList.remove(course);

                return ResponseEntity.accepted().body("Data removed successfully!");
            }
        }

        return ResponseEntity.accepted().body("Course not found!");
    }
}