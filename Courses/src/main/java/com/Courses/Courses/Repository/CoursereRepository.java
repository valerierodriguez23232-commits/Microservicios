package com.Courses.Courses.Repository;

import com.Courses.Courses.Model.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursereRepository extends JpaRepository<Courses, Long> {
}
