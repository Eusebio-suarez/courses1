package com.eusebio.courses.controller;

import com.eusebio.courses.dto.CategoryRequetDTO;
import com.eusebio.courses.dto.CategoryResponseDTO;
import com.eusebio.courses.services.CategoryService;
import com.eusebio.courses.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<CategoryResponseDTO>>>getCategories(){

        List<CategoryResponseDTO> categories = categoryService.getCategories();

        return  ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<List<CategoryResponseDTO>>builder()
                        .message("exito")
                        .success(true)
                        .data(categories)
                        .build()
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>>getCategoryById(@PathVariable Long id){

        CategoryResponseDTO categorie = categoryService.getCategoryById(id);

        return  ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<CategoryResponseDTO>builder()
                        .message("exito")
                        .success(true)
                        .data(categorie)
                        .build()
                );
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<CategoryResponseDTO>>getCategory(@RequestBody CategoryRequetDTO categoryRequetDTO){

        CategoryResponseDTO categorie = categoryService.createCategory(categoryRequetDTO);

        return  ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<CategoryResponseDTO>builder()
                        .message("exito")
                        .success(true)
                        .data(categorie)
                        .build()
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>>updateCategory(@PathVariable Long id,@RequestBody CategoryRequetDTO categoryRequetDTO){

        CategoryResponseDTO categorie = categoryService.updateCategory(id, categoryRequetDTO);

        return  ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<CategoryResponseDTO>builder()
                        .message("exito")
                        .success(true)
                        .data(categorie)
                        .build()
                );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteCategory(@PathVariable Long id) {

        boolean deleted = categoryService.deleteCategory(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.<Boolean>builder()
                            .message("No se pudo eliminar. La categoría no existe")
                            .success(false)
                            .data(false)
                            .build()
                    );
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<Boolean>builder()
                        .message("Categoría eliminada con éxito")
                        .success(true)
                        .data(true)
                        .build()
                );
    }

}
