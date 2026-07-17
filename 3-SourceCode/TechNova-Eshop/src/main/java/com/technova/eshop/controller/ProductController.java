package com.technova.eshop.controller;

import com.technova.eshop.dto.ProductDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    /**
     * API xem danh sách sản phẩm (Public)
     */
    @GetMapping("/public/products")
    public ResponseEntity<String> getProducts() {
        return ResponseEntity.ok("Danh sách sản phẩm...");
    }

    /**
     * API thêm sản phẩm mới (Admin/Staff)
     * Yêu cầu validate Data qua ProductDTO
     */
    @PostMapping("/admin/products")
    public ResponseEntity<String> addProduct(@Valid @RequestBody ProductDTO productDTO) {
        // Giả lập lưu sản phẩm
        return ResponseEntity.ok("Thêm sản phẩm thành công: " + productDTO.getName());
    }
}
