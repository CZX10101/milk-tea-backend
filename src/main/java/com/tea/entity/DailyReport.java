package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DailyReport {
    private Integer id;
    private LocalDate reportDate;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal cashAmount;
    private BigDecimal wechatAmount;
    private BigDecimal alipayAmount;
    private BigDecimal cardAmount;
    private BigDecimal avgOrderAmount;
    private String topProducts;
    private LocalDateTime createdAt;
}