package com.example.one_to_one_exercise.Repository;


import com.example.one_to_one_exercise.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    Teacher getTeacherById(Integer id);
}
