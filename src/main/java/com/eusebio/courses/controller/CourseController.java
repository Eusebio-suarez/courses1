package com.eusebio.courses.controller;

import com.eusebio.courses.dto.CourseRequestDTO;
import com.eusebio.courses.dto.CourseResponseDTO;
import com.eusebio.courses.services.CourseService;
import com.eusebio.courses.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<ApiResponse<CourseResponseDTO>> createCourse(
            @RequestBody CourseRequestDTO request) {

        CourseResponseDTO course = courseService.createCourse(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<CourseResponseDTO>builder()
                        .message("Curso creado con éxito")
                        .success(true)
                        .data(course)
                        .build()
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getCourses() {

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Lista de cursos")
                        .success(true)
                        .data(courseService.getCourses())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> getCourseById(@PathVariable Long id) {

        CourseResponseDTO course = courseService.getCourseById(id);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponseDTO>builder()
                        .message("Curso encontrado")
                        .success(true)
                        .data(course)
                        .build()
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseRequestDTO request) {

        CourseResponseDTO updated = courseService.updateCourse(id, request);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponseDTO>builder()
                        .message("Curso actualizado correctamente")
                        .success(true)
                        .data(updated)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteCourse(@PathVariable Long id) {

        boolean deleted = courseService.deleteCourse(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.<Boolean>builder()
                            .message("No se pudo eliminar, el curso no existe")
                            .success(false)
                            .data(false)
                            .build()
                    );
        }

        return ResponseEntity.ok(
                ApiResponse.<Boolean>builder()
                        .message("Curso eliminado correctamente")
                        .success(true)
                        .data(true)
                        .build()
        );
    }
}
