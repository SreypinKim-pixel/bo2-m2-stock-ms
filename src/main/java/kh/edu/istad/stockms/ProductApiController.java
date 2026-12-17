package kh.edu.istad.stockms;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.mapper.UseMapper;
import kh.edu.istad.stockms.model.Product;
import kh.edu.istad.stockms.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/products")
public class ProductApiController {

    private final ProductRepository productRepository;
    private final UseMapper useMapper;

    public ProductApiController(ProductRepository productRepository, UseMapper useMapper) {
        this.productRepository = productRepository;
        this.useMapper = useMapper;
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(useMapper::productToProductResponse)
                .collect(Collectors.toList());
    }
}
