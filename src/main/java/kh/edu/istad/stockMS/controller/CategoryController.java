package kh.edu.istad.stockMS.controller;

import kh.edu.istad.stockMS.model.Category;
import kh.edu.istad.stockMS.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;

    // Create category
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Category create(@RequestBody Category category) {
        category.setId(null);
        return categoryRepository.save(category);
    }

    // Get all categories
    @GetMapping
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    // Get category by ID
    @GetMapping("/{id}")
    public Category getById(@PathVariable Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));
    }

    // Search and sort categories
    @GetMapping("/filter")
    public List<Category> filterCategories(
            @RequestParam String name,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by("name").descending()
                : Sort.by("name").ascending();

        return categoryRepository.filterCategories(name, sort);
    }

    // Update category icon
    @PatchMapping("/{id}/icon")
    public String updateCategoryIcon(
            @PathVariable Integer id,
            @RequestParam String icon
    ) {
        categoryRepository.updateCategoryIcon(id, icon);
        return "Category icon updated successfully";
    }

    // Delete category
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Integer id) {
        categoryRepository.deleteById(id);
        return "Category deleted successfully";
    }
}