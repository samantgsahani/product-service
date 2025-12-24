package in.samant.microservice.product_service.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.samant.microservice.product_service.model.Products;

public interface ProductRepository extends JpaRepository<Products, Long> {

    // Find product by exact name
    Optional<Products> findByName(String name);

    // Find all products cheaper than given price
    List<Products> findByPriceLessThan(Double price);

    // Find all products costlier than given price
    List<Products> findByPriceGreaterThan(Double price);

    // Find products by keyword in description
    List<Products> findByDescriptionContaining(String keyword);

    // Find products within a price range
    List<Products> findByPriceBetween(Double minPrice, Double maxPrice);
}
