package com.Courses.Courses.Controller;

import com.Courses.Courses.Model.Enrollment;
import com.Courses.Courses.Service.CourseService;
import com.Students.Students.Services.CourseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    // Inyección del servicio
    private final CourseService courseService;

    // Este endpoint recibe la solicitud del Students-Service
    @PostMapping("/enroll")
    public ResponseEntity< String> enrollStudent(@RequestBody Enrollment enrollment) {

        // ¡USO DE enrollStudent EN EL SERVICIO!
        courseService.enrollStudent(enrollment);

        return ResponseEntity.ok("Estudiante matriculado o ya existe el registro.");
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<CourseDTO>> getCoursesByStudentId(@PathVariable Long studentId) {
        // Esto requiere un nuevo método en CourseService que consulte la tabla Enrollment
        List<CourseDTO> courses = courseService.getCoursesByStudentId(studentId);
        return ResponseEntity.ok(courses);
    }
}