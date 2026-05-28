package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.edu.hackathon.common.ApiResponse;
import re.edu.hackathon.dto.request.ProductRequestDto;
import re.edu.hackathon.dto.response.ProductResponseDto;
import re.edu.hackathon.service.IProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    @GetMapping
    public ApiResponse<List<ProductResponseDto>> getAllProducts() {
        List<ProductResponseDto> result = productService.getAllProducts();
        return ApiResponse.success(result, "Lấy danh sách sản phẩm thành công");
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponseDto> getProductById(@PathVariable Long id) {
        ProductResponseDto result = productService.getProductById(id);
        return ApiResponse.success(result, "Lấy chi tiết sản phẩm thành công");
    }

    @PostMapping
    public ApiResponse<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto request) {
        ProductResponseDto result = productService.createProduct(request);
        return ApiResponse.success(result, "Thêm mới sản phẩm thành công");
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDto> updateProduct(
            @PathVariable Long id, 
            @Valid @RequestBody ProductRequestDto request) {
        ProductResponseDto result = productService.updateProductFull(id, request);
        return ApiResponse.success(result, "Cập nhật sản phẩm thành công");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> softDeleteProduct(@PathVariable Long id) {
        productService.softDeleteProduct(id);
        return ApiResponse.success(null, "Xóa sản phẩm thành công");
    }
}
