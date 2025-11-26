package com.eusebio.courses.controller;

import com.eusebio.courses.dto.CourseResponseDTO;
import com.eusebio.courses.dto.StudentRequestDTO;
import com.eusebio.courses.dto.StudentResponseDTO;
import com.eusebio.courses.services.StudentService;
import com.eusebio.courses.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> create(@RequestBody StudentRequestDTO request) {

        StudentResponseDTO student = studentService.createStudent(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<StudentResponseDTO>builder()
                        .success(true)
                        .message("Estudiante creado con éxito")
                        .data(student)
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getAll() {

        List<StudentResponseDTO> students = studentService.getStudents();

        return ResponseEntity.ok(
                ApiResponse.<List<StudentResponseDTO>>builder()
                        .success(true)
                        .message("Lista de estudiantes")
                        .data(students)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getById(@PathVariable Long id) {

        StudentResponseDTO student = studentService.getStudentById(id);

        return ResponseEntity.ok(
                ApiResponse.<StudentResponseDTO>builder()
                        .success(true)
                        .message("Estudiante encontrado")
                        .data(student)
                        .build()
        );
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<ApiResponse<List<CourseResponseDTO>>> getStudentCourses(@PathVariable Long id) {

        List<CourseResponseDTO> courses = studentService.getCoursesByStudent(id);

        return ResponseEntity.ok(
                ApiResponse.<List<CourseResponseDTO>>builder()
                        .success(true)
                        .message("Cursos matriculados")
                        .data(courses)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> update(
            @PathVariable Long id,
            @RequestBody StudentRequestDTO request) {

        StudentResponseDTO student = studentService.updateStudent(id, request);

        return ResponseEntity.ok(
                ApiResponse.<StudentResponseDTO>builder()
                        .success(true)
                        .message("Estudiante actualizado")
                        .data(student)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Boolean>> delete(@PathVariable Long id) {

        boolean deleted = studentService.deleteStudent(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.<Boolean>builder()
                            .success(false)
                            .message("No se pudo eliminar. El estudiante no existe")
                            .data(false)
                            .build());
        }

        return ResponseEntity.ok(
                ApiResponse.<Boolean>builder()
                        .success(true)
                        .message("Estudiante eliminado")
                        .data(true)
                        .build()
        );
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> addCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId
    ) {

        StudentResponseDTO updated = studentService.addCourseToStudent(studentId, courseId);

        return ResponseEntity.ok(
                ApiResponse.<StudentResponseDTO>builder()
                        .success(true)
                        .message("Curso asignado correctamente")
                        .data(updated)
                        .build()
        );
    }
}
