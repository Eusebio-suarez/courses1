package com.eusebio.courses.services;

import com.eusebio.courses.dto.CourseRequestDTO;
import com.eusebio.courses.dto.CourseResponseDTO;
import com.eusebio.courses.entity.CategoryEntity;
import com.eusebio.courses.entity.CourseEntity;
import com.eusebio.courses.repository.CategoryRepository;
import com.eusebio.courses.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;


    public CourseResponseDTO createCourse(CourseRequestDTO request) {

        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        CourseEntity course = CourseEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .category(category)
                .build();

        CourseEntity saved = courseRepository.save(course);

        return mapToDTO(saved);
    }

    public List<CourseResponseDTO> getCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public CourseResponseDTO getCourseById(Long id) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return mapToDTO(course);
    }

    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request) {

        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCategory(category);

        CourseEntity updated = courseRepository.save(course);

        return mapToDTO(updated);
    }

    public boolean deleteCourse(Long id) {

        if (!courseRepository.existsById(id)) {
            return false;
        }

        courseRepository.deleteById(id);
        return true;
    }

    private CourseResponseDTO mapToDTO(CourseEntity course) {
        return CourseResponseDTO.builder()
                .title(course.getTitle())
                .description(course.getDescription())
                .categoryName(course.getCategory().getName())
                .build();
    }
}
