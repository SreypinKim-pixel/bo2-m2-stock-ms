
package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.CategoryCreateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.ProductCreateRequest;
import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.model.Product;
import kh.edu.istad.stockms.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UseMapper {

    UserResponse userToUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    // Category mappings
    CategoryResponse categoryToCategoryResponse(Category category);

    @Mapping(target = "id", ignore = true)
    Category mapCategoryCreateRequestToCategory(CategoryCreateRequest categoryCreateRequest);

    // Product mappings
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductResponse productToProductResponse(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    Product mapProductCreateRequestToProduct(ProductCreateRequest productCreateRequest);
}
