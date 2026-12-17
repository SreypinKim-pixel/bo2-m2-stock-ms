package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.ProductCreateRequest;
import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.mapper.UseMapper;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.model.Product;
import kh.edu.istad.stockms.repository.CategoryRepository;
import kh.edu.istad.stockms.repository.ProductRepository;
import kh.edu.istad.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UseMapper productMapper;

    @Override
    public ProductResponse create(ProductCreateRequest productCreateRequest) {
        Category category = categoryRepository.findById(productCreateRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with id: " + productCreateRequest.categoryId()
                ));

        Product product = productMapper.mapProductCreateRequestToProduct(productCreateRequest);
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);
        return productMapper.productToProductResponse(savedProduct);
    }
}