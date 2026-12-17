package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CategoryCreateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    List<CategoryResponse> searchByName(String name);
}