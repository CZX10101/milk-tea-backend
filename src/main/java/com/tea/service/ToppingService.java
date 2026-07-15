package com.tea.service;

import com.tea.entity.Topping;
import com.tea.mapper.ToppingMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ToppingService {

    private final JdbcTemplate jdbcTemplate;
    private final ToppingMapper toppingMapper;

    public List<Topping> getAllToppings() {
        String sql = "SELECT * FROM topping WHERE status = 1 ORDER BY id";
        return jdbcTemplate.query(sql, toppingMapper);
    }
}