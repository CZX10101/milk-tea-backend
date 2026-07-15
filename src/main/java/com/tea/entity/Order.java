package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order {
    private Integer id;
    private String orderNo;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal actualAmount;
    private String paymentMethod;
    private Integer status;
    private String customerName;
    private String customerPhone;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}