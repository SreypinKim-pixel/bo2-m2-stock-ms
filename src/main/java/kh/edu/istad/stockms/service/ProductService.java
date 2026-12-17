package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.ProductCreateRequest;
import kh.edu.istad.stockms.dto.ProductResponse;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {

    ProductResponse create(ProductCreateRequest productCreateRequest);
}