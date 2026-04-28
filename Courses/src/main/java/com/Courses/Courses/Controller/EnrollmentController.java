package com.Courses.Courses.Controller;

import com.Courses.Courses.Model.Enrollment;
import com.Courses.Courses.Repository.EnrollmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController   // 🔥 IMPORTANTE
@RequestMapping("/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentRepository repository;

    public EnrollmentController(EnrollmentRepository repository) {
        this.repository = repository;
    }

    // ✅ GUARDAR INSCRIPCIÓN
    @PostMapping
    public Enrollment save(@RequestBody Enrollment enrollment) {

        // 🔒 Evita duplicados
        if (repository.findByStudentIdAndCourseId(
                enrollment.getStudentId(),
                enrollment.getCourseId()
        ).isPresent()) {

            throw new RuntimeException("El estudiante ya está inscrito en este curso");
        }

        return repository.save(enrollment);
    }

    // ✅ LISTAR INSCRIPCIONES
    @GetMapping
    public List<Enrollment> list() {
        return repository.findAll();
    }
}