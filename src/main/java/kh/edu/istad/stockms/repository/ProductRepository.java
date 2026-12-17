package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT DISTINCT p
        FROM Product AS p
        JOIN p.inventories AS i
        WHERE p.isAvailable = ?1 AND i.quantity > ?2
    """)
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);
}
