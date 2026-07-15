package com.tea.service;

import com.tea.entity.Product;
import com.tea.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final JdbcTemplate jdbcTemplate;
    private final ProductMapper productMapper;

    public List<Product> getAllProducts() {
        String sql = "SELECT * FROM product WHERE status = 1 ORDER BY sort_order, id";
        return jdbcTemplate.query(sql, productMapper);
    }
}