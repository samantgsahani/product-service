package in.samant.microservice.product_service.service;


import java.util.List;
import in.samant.microservice.product_service.dto.ProductDto;

public interface ProductService {
    ProductDto createProduct(ProductDto dto);
    ProductDto getProductById(Long id);
    List<ProductDto> getAllProducts();
    ProductDto updateProduct(Long id, ProductDto dto);
    void deleteProduct(Long id);
}
