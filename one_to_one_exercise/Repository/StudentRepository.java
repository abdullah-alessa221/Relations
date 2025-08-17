package com.example.one_to_one_exercise.Repository;

import com.example.one_to_one_exercise.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    Student getStudentById(Integer id);

}
