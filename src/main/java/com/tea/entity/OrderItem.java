package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderItem {
    private Integer id;
    private Integer orderId;
    private Integer productId;
    private String productName;
    private String spec;
    private String sugarLevel;
    private BigDecimal unitPrice;
    private Integer quantity;
    private BigDecimal subtotal;
    private String toppings;
    private LocalDateTime createdAt;
}