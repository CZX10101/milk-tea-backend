package com.tea.controller;

import com.tea.entity.Product;
import com.tea.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/list")
    public List<Product> getProductList() {
        return productService.getAllProducts();
    }
}