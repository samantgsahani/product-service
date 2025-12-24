package in.samant.microservice.product_service.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.samant.microservice.product_service.dto.ProductDto;
import in.samant.microservice.product_service.model.Products;
import in.samant.microservice.product_service.repository.ProductRepository;
import in.samant.microservice.product_service.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public ProductDto createProduct(ProductDto dto) {
        Products product = new Products();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        productRepository.save(product);
        return dto;
    }

    @Override
    public ProductDto getProductById(Long id) {
        Products product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        return new ProductDto(product.getName(), product.getDescription(), product.getPrice());
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
            .stream()
            .map(p -> new ProductDto(p.getName(), p.getDescription(), p.getPrice()))
            .collect(Collectors.toList());
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto dto) {
        Products product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        productRepository.save(product);
        return dto;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
