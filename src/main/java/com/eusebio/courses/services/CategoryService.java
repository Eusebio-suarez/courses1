package com.eusebio.courses.services;

import com.eusebio.courses.dto.CategoryRequetDTO;
import com.eusebio.courses.dto.CategoryResponseDTO;
import com.eusebio.courses.entity.CategoryEntity;
import com.eusebio.courses.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponseDTO> getCategories(){

        return categoryRepository.findAll().stream()
                .map(c -> CategoryResponseDTO.builder()
                        .name(c.getName())
                        .description(c.getDescription())
                        .build()
                )
                .toList();
    }

    public CategoryResponseDTO createCategory(CategoryRequetDTO request){

        CategoryEntity category = CategoryEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        CategoryEntity categoryCreated = categoryRepository.save(category);

        return  CategoryResponseDTO.builder()
                .name(categoryCreated.getName())
                .description(categoryCreated.getDescription())
                .build();
    }

    public CategoryResponseDTO getCategoryById(Long id) {

        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return CategoryResponseDTO.builder()
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    public CategoryResponseDTO updateCategory(Long id, CategoryRequetDTO request) {

        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        CategoryEntity updated = categoryRepository.save(category);

        return CategoryResponseDTO.builder()
                .name(updated.getName())
                .description(updated.getDescription())
                .build();
    }


    public boolean deleteCategory(Long id) {

        if (!categoryRepository.existsById(id)) {
            return false;
        }

        categoryRepository.deleteById(id);
        return true;
    }

}
