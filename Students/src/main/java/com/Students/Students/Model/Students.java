package com.Students.Students.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Students {
    @Id
    private Long id;
    private String firstName;
    private String lastName;

    //NUEVO CAMPO: ID del curso en el que se matriculará
    private Long courseId;
}


