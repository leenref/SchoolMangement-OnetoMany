package com.example.schoolmangementonetoone.Controller;

import com.example.schoolmangementonetoone.ApiResponse.ApiResponse;
import com.example.schoolmangementonetoone.Model.Course;
import com.example.schoolmangementonetoone.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public List<Course> getAllCourses() {
        return courseService.getAll();
    }


    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course) {
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @RequestBody @Valid Course course) {
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted"));
    }


    @GetMapping("/teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherName(@PathVariable Integer courseId) {
        String name = courseService.getTeacherNameByCourseId(courseId);
        return ResponseEntity.ok(name);
    }

}
