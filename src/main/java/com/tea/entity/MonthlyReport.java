package com.tea.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MonthlyReport {
    private Integer id;
    private String reportMonth;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal cashAmount;
    private BigDecimal wechatAmount;
    private BigDecimal alipayAmount;
    private BigDecimal cardAmount;
    private BigDecimal avgOrderAmount;
    private String dailyDetails;
    private String topProducts;
    private LocalDateTime createdAt;
}