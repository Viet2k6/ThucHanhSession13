package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.edu.hackathon.dto.request.ProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;
import re.edu.hackathon.entity.Product;
import re.edu.hackathon.exception.CustomException;
import re.edu.hackathon.repository.ProductRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAllActive().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        return convertToResponseDto(findActiveProduct(id));
    }

    @Override
    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto request) {
        Product product = Product.builder()
                .code(request.getCode())
                .name(request.getName())
                .sku(request.getSku())
                .description(request.getDescription())
                .stockQuantity(request.getStockQuantity())
                .unitPrice(request.getUnitPrice())
                .category(request.getCategory())
                .brand(request.getBrand())
                .weight(request.getWeight())
                .color(request.getColor())
                .isDeleted(false)
                .build();
        return convertToResponseDto(productRepository.save(product));
    }

    @Override
    @Transactional
    public ProductResponseDto updateProductFull(Long id, ProductRequestDto request) {
        Product product = findActiveProduct(id);

        product.setCode(request.getCode());
        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setDescription(request.getDescription());
        product.setStockQuantity(request.getStockQuantity());
        product.setUnitPrice(request.getUnitPrice());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setWeight(request.getWeight());
        product.setColor(request.getColor());

        return convertToResponseDto(productRepository.save(product));
    }

    @Override
    @Transactional
    public void softDeleteProduct(Long id) {
        Product product = findActiveProduct(id);
        product.setDeleted(true);
        productRepository.save(product);
    }


    private Product findActiveProduct(Long id) {
        return productRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new CustomException("Không tìm thấy sản phẩm với id: " + id, 404));
    }

    private ProductResponseDto convertToResponseDto(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .sku(product.getSku())
                .description(product.getDescription())
                .stockQuantity(product.getStockQuantity())
                .unitPrice(product.getUnitPrice())
                .category(product.getCategory())
                .brand(product.getBrand())
                .weight(product.getWeight())
                .color(product.getColor())
                .build();
    }
}
