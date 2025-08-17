package com.example.one_to_one_exercise.Controller;

import com.example.one_to_one_exercise.Api.ApiException;
import com.example.one_to_one_exercise.Api.ApiResponse;
import com.example.one_to_one_exercise.DTO.CourseDTO;
import com.example.one_to_one_exercise.Model.Course;
import com.example.one_to_one_exercise.Model.Student;
import com.example.one_to_one_exercise.Model.Teacher;
import com.example.one_to_one_exercise.Repository.CourseRepository;
import com.example.one_to_one_exercise.Repository.TeacherRepository;
import com.example.one_to_one_exercise.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId,@RequestBody @Valid CourseDTO courseDTO){
        Teacher teacher =  teacherRepository.getTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        courseService.addCourse(teacherId,courseDTO);
        return ResponseEntity.status(200).body(new ApiResponse(teacher.getName()+" Added successfully"));
    }

    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer courseId,@RequestBody @Valid CourseDTO courseDTO){
        Course course = courseRepository.getCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        courseService.updateCourse(courseId,courseDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated"));
    }

    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer courseId){
        Course course = courseRepository.getCourseById(courseId);

        if(course == null){
            throw new ApiException("Not found");
        }

        courseService.deleteCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
    }

    @GetMapping("/teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherNameByCourseId(@PathVariable Integer courseId) {
        String teacherName = courseService.getTeacherNameByCourseId(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher name: " + teacherName));
    }

    @GetMapping("/by-course/{courseId}")
    public ResponseEntity<?> getStudentsByCourse(@PathVariable Integer courseId) {
        return ResponseEntity.status(200).body(courseService.getStudentsByCourse(courseId));
    }
}
