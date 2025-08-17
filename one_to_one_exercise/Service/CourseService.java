package com.example.one_to_one_exercise.Service;

import com.example.one_to_one_exercise.Api.ApiException;
import com.example.one_to_one_exercise.DTO.CourseDTO;
import com.example.one_to_one_exercise.DTO.StudentDTO;
import com.example.one_to_one_exercise.Model.Course;
import com.example.one_to_one_exercise.Model.Student;
import com.example.one_to_one_exercise.Model.Teacher;
import com.example.one_to_one_exercise.Repository.CourseRepository;
import com.example.one_to_one_exercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public void addCourse(Integer teacherId,CourseDTO courseDTO){
        Teacher teacher = teacherRepository.getTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        Course course = new Course();

        course.setName(courseDTO.getName());
        course.setTeacher(teacher);

        courseRepository.save(course);
    }

    public void updateCourse(Integer courseId, CourseDTO courseDTO){
        Course course = courseRepository.getCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        course.setName(courseDTO.getName());
        courseRepository.save(course);
    }

    public void deleteCourse(Integer id){
        Course course = courseRepository.getCourseById(id);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        courseRepository.delete(course);
    }

    public String getTeacherNameByCourseId(Integer courseId) {
        Course course = courseRepository.getCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        Teacher teacher = course.getTeacher();
        if (teacher == null) {
            throw new ApiException("This course has no teacher assigned");
        }

        return teacher.getName();
    }

    public List<StudentDTO> getStudentsByCourse(Integer courseId) {
        Course course = courseRepository.getCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        return course.getStudents().stream().
                map(s -> new StudentDTO(s.getId(),s.getName(),s.getMajor())).toList();
    }

}
