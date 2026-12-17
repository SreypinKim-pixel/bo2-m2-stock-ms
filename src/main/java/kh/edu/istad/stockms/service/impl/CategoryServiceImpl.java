package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.CategoryCreateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.mapper.UseMapper;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.repository.CategoryRepository;
import kh.edu.istad.stockms.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UseMapper categoryMapper;

    @Override
    public CategoryResponse create(CategoryCreateRequest categoryCreateRequest) {
        Category category = categoryMapper.mapCategoryCreateRequestToCategory(categoryCreateRequest);
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.categoryToCategoryResponse(savedCategory);
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::categoryToCategoryResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse getById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with id: " + id
                ));
        return categoryMapper.categoryToCategoryResponse(category);
    }

    @Override
    public List<CategoryResponse> searchByName(String name) {
        Sort sort = Sort.by(Sort.Direction.ASC, "id");
        if (name == null || name.trim().isEmpty()) {
            return categoryRepository.findAll(sort)
                    .stream()
                    .map(categoryMapper::categoryToCategoryResponse)
                    .collect(Collectors.toList());
        }
        return categoryRepository.filterCategories(name.trim(), sort)
                .stream()
                .map(categoryMapper::categoryToCategoryResponse)
                .collect(Collectors.toList());
    }
}