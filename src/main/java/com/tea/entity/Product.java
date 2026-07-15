package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product {
    private Integer id;
    private String name;
    private String category;
    private BigDecimal basePrice;
    private Boolean isHotAvailable;
    private Boolean isColdAvailable;
    private String sugarLevels;
    private Integer status;
    private Integer sortOrder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}