package com.example.one_to_one_exercise.Controller;

import com.example.one_to_one_exercise.Api.ApiResponse;
import com.example.one_to_one_exercise.DTO.StudentDTO;
import com.example.one_to_one_exercise.Model.Student;
import com.example.one_to_one_exercise.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addStudent(@RequestBody StudentDTO student) {
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateStudent(@PathVariable Integer id, @RequestBody StudentDTO student) {
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }

    @PutMapping("/change-major/{studentId}/{major}")
    public ResponseEntity<ApiResponse> changeMajor(@PathVariable Integer studentId,
                                                   @PathVariable String major) {
        studentService.changeStudentMajor(studentId, major);
        return ResponseEntity.status(200).body(new ApiResponse("Major changed and all courses dropped"));
    }

    @PostMapping("/assign/{studentId}/{courseId}")
    public ResponseEntity<?> assignStudentToCourse(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        studentService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Student assigned to course successfully"));
    }



}
