package com.vivek.Controller;

import com.vivek.modal.Category;
import com.vivek.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<Category>> getCategoriesBySalon(@PathVariable Long salonId) throws Exception{
        Set<Category> categories = categoryService.getAllCategoriesBySalon(salonId);
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{Id}")
    public ResponseEntity<Category> getCategoriesById(@PathVariable Long Id) throws Exception{
        Category categories = categoryService.getCategoryById(Id);
        return ResponseEntity.ok(categories);
    }
}
