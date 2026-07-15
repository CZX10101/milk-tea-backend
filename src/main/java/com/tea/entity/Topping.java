package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Topping {
    private Integer id;
    private String name;
    private BigDecimal price;
    private Integer status;
    private LocalDateTime createdAt;
}