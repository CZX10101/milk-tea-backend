package com.tea.mapper;

import com.tea.entity.Topping;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class ToppingMapper implements RowMapper<Topping> {

    @Override
    public Topping mapRow(ResultSet rs, int rowNum) throws SQLException {
        Topping topping = new Topping();
        topping.setId(rs.getInt("id"));
        topping.setName(rs.getString("name"));
        topping.setPrice(rs.getBigDecimal("price"));
        topping.setStatus(rs.getInt("status"));
        topping.setCreatedAt(rs.getTimestamp("created_at") != null ?
                rs.getTimestamp("created_at").toLocalDateTime() : null);
        return topping;
    }
}