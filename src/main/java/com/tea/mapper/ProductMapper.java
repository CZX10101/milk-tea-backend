package com.tea.mapper;

import com.tea.entity.Product;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class ProductMapper implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
        Product product = new Product();
        product.setId(rs.getInt("id"));
        product.setName(rs.getString("name"));
        product.setCategory(rs.getString("category"));
        product.setBasePrice(rs.getBigDecimal("base_price"));
        product.setIsHotAvailable(rs.getBoolean("is_hot_available"));
        product.setIsColdAvailable(rs.getBoolean("is_cold_available"));
        product.setSugarLevels(rs.getString("sugar_levels"));
        product.setStatus(rs.getInt("status"));
        product.setSortOrder(rs.getInt("sort_order"));
        product.setCreatedAt(rs.getTimestamp("created_at") != null ?
                rs.getTimestamp("created_at").toLocalDateTime() : null);
        product.setUpdatedAt(rs.getTimestamp("updated_at") != null ?
                rs.getTimestamp("updated_at").toLocalDateTime() : null);
        return product;
    }
}