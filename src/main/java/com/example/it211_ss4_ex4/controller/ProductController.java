package com.example.it211_ss4_ex4.controller;

import com.example.it211_ss4_ex4.model.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    // Danh sách giả lập DataBase
    private List<Product> products = new ArrayList<>(List.of(
            new Product("P001", "Bàn phím cơ", 1500000),
            new Product("P002", "Chuột không dây", 500000)
    ));

    // Thêm hàm GET này để bạn dễ dàng test xem danh sách đang có gì
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    // 1. CẬP NHẬT (PUT)
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product productUpdates) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (existingProduct.isPresent()) {
            Product currentProduct = existingProduct.get();
            currentProduct.setName(productUpdates.getName());
            currentProduct.setPrice(productUpdates.getPrice());
            return new ResponseEntity<>(currentProduct, HttpStatus.OK); // Trả về 200 OK
        } else {
            return new ResponseEntity<>("Lỗi: Không tìm thấy sản phẩm có ID " + productId, HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }

    // 2. XÓA (DELETE)
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        boolean isRemoved = products.removeIf(p -> p.getProductId().equals(productId));

        if (isRemoved) {
            return new ResponseEntity<>("Đã xóa thành công sản phẩm: " + productId, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Lỗi: Không thể xóa vì không tìm thấy sản phẩm có ID " + productId, HttpStatus.NOT_FOUND);
        }
    }
}