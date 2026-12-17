package kh.edu.istad.stockms;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.mapper.UseMapper;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/categories")
public class UpdateCategoryController {

    private final CategoryRepository categoryRepository;
    private final UseMapper useMapper;

    public UpdateCategoryController(CategoryRepository categoryRepository, UseMapper useMapper) {
        this.categoryRepository = categoryRepository;
        this.useMapper = useMapper;
    }

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(@PathVariable Integer id,
                                           @RequestBody CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

        category.setName(request.name());
        Category updated = categoryRepository.save(category);
        return useMapper.categoryToCategoryResponse(updated);
    }

    public record CategoryUpdateRequest(String name) {
    }
}
