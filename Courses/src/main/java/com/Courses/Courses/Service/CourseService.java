package com.Courses.Courses.Service;


import com.Courses.Courses.Model.Courses;
import com.Courses.Courses.Model.Enrollment;
import com.Courses.Courses.Repository.CoursereRepository;
import com.Courses.Courses.Repository.EnrollmentRepository;
import com.Students.Students.Services.CourseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    // Inyección de Repositorios (PostgreSQL)
    private final CoursereRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    // ------------------------------------------------------------------
    // 1. Lógica para Registrar Matrícula (Recibida del Students Service)
    // ------------------------------------------------------------------

    public Enrollment enrollStudent(Enrollment newEnrollment) {

        // **Validación para evitar duplicados** (Solución a registros duplicados)
        Optional< Enrollment> existingEnrollment = enrollmentRepository.findByStudentIdAndCourseId(
                newEnrollment.getStudentId(),
                newEnrollment.getCourseId()
        );

        if (existingEnrollment.isPresent()) {
            System.out.println("ADVERTENCIA: Intento de matrícula duplicado para Estudiante " + newEnrollment.getStudentId() + " en Curso " + newEnrollment.getCourseId());
            return existingEnrollment.get();
        }

        // Si no existe, guarda el nuevo registro en la tabla 'enrollment'
        return enrollmentRepository.save(newEnrollment);
    }

    // ------------------------------------------------------------------
    // 2. Lógica para Consulta Compuesta (Llamada del Students Service)
    // ------------------------------------------------------------------

    /**
     * Consulta la tabla Enrollment y la tabla Course para obtener los detalles
     * de los cursos de un estudiante.
     */
    public List<CourseDTO> getCoursesByStudentId(Long studentId) {

        // 1. Buscar las matrículas (relaciones) del estudiante en la tabla Enrollment
        List< Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);

        // 2. Extraer los IDs de los cursos matriculados
        List< Long> courseIds = enrollments.stream()
                .map(Enrollment::getCourseId)
                .collect(Collectors.toList());

        // 3. Buscar los detalles de los cursos en la tabla Courses
        // Se usa findAllById para buscar todos los cursos cuyos IDs están en la lista
        List<Courses> courses = courseRepository.findAllById(courseIds);

        // 4. Mapear las entidades Course a los DTOs de respuesta (CourseDTO)
        return courses.stream()
                .map(course -> new CourseDTO(course.getId(), course.getCourseName(), course.getInstructor()))
                .collect(Collectors.toList());
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}

