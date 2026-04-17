package com.Courses.Courses.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Courses {
    @Id

    private Long id;

    private String courseName;
    private String instructor;
    // ... otros campos
}
