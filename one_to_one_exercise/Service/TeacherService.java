package com.example.one_to_one_exercise.Service;

import com.example.one_to_one_exercise.Api.ApiException;
import com.example.one_to_one_exercise.Model.Teacher;
import com.example.one_to_one_exercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<Teacher> getAll(){
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher){
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher){
        Teacher oldTeacher = teacherRepository.getTeacherById(id);

        if (oldTeacher == null) {
            throw new ApiException("Teacher with this id: "+id+" not found");
        }

        oldTeacher.setName(teacher.getName());
        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setEmail(teacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){
        Teacher teacher = teacherRepository.getTeacherById(id);

        if (teacher == null) {
            throw new ApiException("Teacher with this id: "+id+" not found!");
        }

        teacherRepository.delete(teacher);
    }

    public Teacher getTeacherDetails(Integer id){
        Teacher teacher = teacherRepository.getTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher with this id: "+id+" not found");
        }

        return teacher;
    }



}
