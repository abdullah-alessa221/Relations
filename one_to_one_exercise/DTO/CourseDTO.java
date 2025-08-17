package com.example.one_to_one_exercise.DTO;


import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class CourseDTO {

   @NotEmpty(message = "Name is required")
   @Column(columnDefinition = "varchar(30) not null")
    private String name;

}