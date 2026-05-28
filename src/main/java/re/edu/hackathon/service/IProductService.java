package re.edu.hackathon.service;

import re.edu.hackathon.dto.request.ProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;

import java.util.List;

public interface IProductService {
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto getProductById(Long id);
    ProductResponseDto createProduct(ProductRequestDto request);
    ProductResponseDto updateProductFull(Long id, ProductRequestDto request);
    void softDeleteProduct(Long id);
}
