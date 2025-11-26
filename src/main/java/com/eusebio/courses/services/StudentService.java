package com.eusebio.courses.services;

import com.eusebio.courses.dto.CourseResponseDTO;
import com.eusebio.courses.dto.StudentRequestDTO;
import com.eusebio.courses.dto.StudentResponseDTO;
import com.eusebio.courses.entity.CourseEntity;
import com.eusebio.courses.entity.StudentEntity;
import com.eusebio.courses.repository.CourseRepository;
import com.eusebio.courses.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;

    public List<StudentResponseDTO> getStudents() {
        return studentRepository.findAll()
                .stream()
                .map(s ->  StudentResponseDTO.builder()
                        .email(s.getEmail())
                        .name(s.getName())
                        .build()
                )
                .toList();
    }

    public StudentResponseDTO createStudent(StudentRequestDTO request) {

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Ya existe un estudiante con ese email");
        }

        StudentEntity student = StudentEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();

        StudentEntity studentCretated =studentRepository.save(student);

        return mapToDTO(studentCretated);
    }

    public StudentResponseDTO getStudentById(Long id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no se encontro el estudiante"));

        return mapToDTO(student);
    }

    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO request) {

        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        if (!student.getEmail().equals(request.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado por otro estudiante");
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());

        return mapToDTO(studentRepository.save(student));
    }

    public boolean deleteStudent(Long id) {
        if (!studentRepository.existsById(id)){
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    public List<CourseResponseDTO> getCoursesByStudent(Long studentId) {

        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        return student.getCourses().stream()
                .map(c -> CourseResponseDTO.builder()
                        .title(c.getTitle())
                        .description(c.getDescription())
                        .categoryName(c.getCategory().getName())
                        .build()
                )
                .toList();
    }

    public StudentResponseDTO addCourseToStudent(Long studentId, Long courseId) {

        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        student.getCourses().add(course);

        studentRepository.save(student);

        return mapToDTO(student);
    }


    private StudentResponseDTO mapToDTO(StudentEntity student) {
        return StudentResponseDTO.builder()
                .name(student.getName())
                .email(student.getEmail())
                .build();
    }
}