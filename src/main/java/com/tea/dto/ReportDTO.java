package com.tea.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class ReportDTO {
    private String date;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal cashAmount;
    private BigDecimal wechatAmount;
    private BigDecimal alipayAmount;
    private BigDecimal cardAmount;
    private BigDecimal avgOrderAmount;
    private List<Map<String, Object>> topProducts;
    private List<DailyDetail> dailyDetails;

    @Data
    public static class DailyDetail {
        private String date;
        private Integer orders;
        private BigDecimal revenue;
    }
}