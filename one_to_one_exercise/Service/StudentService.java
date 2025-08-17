package com.example.one_to_one_exercise.Service;

import com.example.one_to_one_exercise.Api.ApiException;
import com.example.one_to_one_exercise.DTO.StudentDTO;
import com.example.one_to_one_exercise.Model.Course;
import com.example.one_to_one_exercise.Model.Student;
import com.example.one_to_one_exercise.Repository.CourseRepository;
import com.example.one_to_one_exercise.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public void addStudent(StudentDTO studentDTO) {
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setMajor(studentDTO.getMajor());
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, StudentDTO studentDTO) {


        Student oldStudent = studentRepository.getStudentById(id);
        if (oldStudent == null) {
            throw new ApiException("Student not found");
        }

        oldStudent.setName(studentDTO.getName());
        oldStudent.setMajor(studentDTO.getMajor());

        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id) {
        Student student = studentRepository.getStudentById(id);
        if (student == null) {
            throw new ApiException("Student not found");
        }
        studentRepository.delete(student);
    }

    public void changeStudentMajor(Integer studentId, String newMajor) {
        Student student = studentRepository.getStudentById(studentId);

        if (student == null) {
            throw new ApiException("Student not found");
        }

        for(Course c: student.getCourses()){
            c.getStudents().remove(student);
            courseRepository.save(c);
        }

        student.getCourses().clear();

        student.setMajor(newMajor);
        studentRepository.save(student);

    }

    public void assignStudentToCourse(Integer studentId, Integer courseId){

        Student student = studentRepository.getStudentById(studentId);
        Course course = courseRepository.getCourseById(courseId);

        if (student == null) {
            throw new ApiException("Student not found");
        }
        if (course == null) {
            throw new ApiException("Student not found");
        }

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);
        courseRepository.save(course);
    }

}