package com.Courses.Courses.Controller;

import com.Courses.Courses.Model.Courses;
import com.Courses.Courses.Model.Enrollment;
import com.Courses.Courses.Repository.CoursereRepository;
import com.Courses.Courses.Service.CourseService;
import com.Students.Students.Services.CourseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CourseController {

    private final CoursereRepository courseRepository;
    private final CourseService courseService;

    // ✅ 1. CREAR CURSO
    @PostMapping
    public ResponseEntity<Courses> createCourse(@RequestBody Courses course) {
        return ResponseEntity.ok(courseRepository.save(course));
    }

    // ✅ 2. LISTAR TODOS LOS CURSOS (TE FALTABA ESTE 🔥)
    @GetMapping
    public ResponseEntity<List<Courses>> getAllCourses() {
        return ResponseEntity.ok(courseRepository.findAll());
    }

    // ✅ 3. INSCRIBIR ESTUDIANTE
    @PostMapping("/enroll")
    public ResponseEntity<String> enrollStudent(@RequestBody Enrollment enrollment) {
        courseService.enrollStudent(enrollment);
        return ResponseEntity.ok("Estudiante matriculado correctamente");
    }

    // ✅ 4. VER INSCRIPCIONES
    @GetMapping("/enrollments")
    public ResponseEntity<List<Enrollment>> getAllEnrollments() {
        return ResponseEntity.ok(courseService.getAllEnrollments());
    }

    // ✅ 5. VER CURSOS DE UN ESTUDIANTE
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<CourseDTO>> getCoursesByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(courseService.getCoursesByStudentId(studentId));
    }
}