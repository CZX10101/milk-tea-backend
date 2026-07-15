package com.tea.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tea.dto.ReportDTO;
import com.tea.entity.DailyReport;
import com.tea.entity.MonthlyReport;
import com.tea.entity.Order;
import com.tea.entity.OrderItem;
import com.tea.mapper.OrderItemMapper;
import com.tea.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final JdbcTemplate jdbcTemplate;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final ObjectMapper objectMapper;

    public ReportDTO getDailyReport(LocalDate date) {
        return generateDailyReport(date);
    }

    private ReportDTO generateDailyReport(LocalDate date) {
        // 查询当天所有已完成订单
        String orderSql = "SELECT * FROM orders WHERE status = 2 AND DATE(created_at) = ?";
        List<Order> orders = jdbcTemplate.query(orderSql, orderMapper, date.toString());

        ReportDTO dto = new ReportDTO();
        dto.setDate(date.toString());
        dto.setTotalOrders(orders.size());

        BigDecimal totalRevenue = BigDecimal.ZERO;
        BigDecimal cashAmount = BigDecimal.ZERO;
        BigDecimal wechatAmount = BigDecimal.ZERO;
        BigDecimal alipayAmount = BigDecimal.ZERO;
        BigDecimal cardAmount = BigDecimal.ZERO;

        for (Order order : orders) {
            BigDecimal actual = order.getActualAmount();
            totalRevenue = totalRevenue.add(actual);
            switch (order.getPaymentMethod()) {
                case "现金" -> cashAmount = cashAmount.add(actual);
                case "微信" -> wechatAmount = wechatAmount.add(actual);
                case "支付宝" -> alipayAmount = alipayAmount.add(actual);
                case "会员卡" -> cardAmount = cardAmount.add(actual);
            }
        }

        dto.setTotalRevenue(totalRevenue);
        dto.setCashAmount(cashAmount);
        dto.setWechatAmount(wechatAmount);
        dto.setAlipayAmount(alipayAmount);
        dto.setCardAmount(cardAmount);
        dto.setAvgOrderAmount(orders.size() > 0 ?
                totalRevenue.divide(new BigDecimal(orders.size()), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO);
        dto.setTopProducts(getTopProducts(date));

        return dto;
    }

    private List<Map<String, Object>> getTopProducts(LocalDate date) {
        String sql = "SELECT product_name, SUM(quantity) as sales, SUM(subtotal) as revenue " +
                "FROM order_item WHERE DATE(created_at) = ? " +
                "GROUP BY product_name ORDER BY sales DESC LIMIT 10";
        return jdbcTemplate.queryForList(sql, date.toString());
    }

    public ReportDTO getMonthlyReport(String month) {
        return generateMonthlyReport(month);
    }

    private ReportDTO generateMonthlyReport(String month) {
        String[] parts = month.split("-");
        int year = Integer.parseInt(parts[0]);
        int monthNum = Integer.parseInt(parts[1]);
        LocalDate startDate = LocalDate.of(year, monthNum, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        String orderSql = "SELECT * FROM orders WHERE status = 2 AND DATE(created_at) BETWEEN ? AND ?";
        List<Order> orders = jdbcTemplate.query(orderSql, orderMapper, startDate.toString(), endDate.toString());

        ReportDTO dto = new ReportDTO();
        dto.setDate(month);
        dto.setTotalOrders(orders.size());

        BigDecimal totalRevenue = BigDecimal.ZERO;
        BigDecimal cashAmount = BigDecimal.ZERO;
        BigDecimal wechatAmount = BigDecimal.ZERO;
        BigDecimal alipayAmount = BigDecimal.ZERO;
        BigDecimal cardAmount = BigDecimal.ZERO;

        for (Order order : orders) {
            BigDecimal actual = order.getActualAmount();
            totalRevenue = totalRevenue.add(actual);
            switch (order.getPaymentMethod()) {
                case "现金" -> cashAmount = cashAmount.add(actual);
                case "微信" -> wechatAmount = wechatAmount.add(actual);
                case "支付宝" -> alipayAmount = alipayAmount.add(actual);
                case "会员卡" -> cardAmount = cardAmount.add(actual);
            }
        }

        dto.setTotalRevenue(totalRevenue);
        dto.setCashAmount(cashAmount);
        dto.setWechatAmount(wechatAmount);
        dto.setAlipayAmount(alipayAmount);
        dto.setCardAmount(cardAmount);
        dto.setAvgOrderAmount(orders.size() > 0 ?
                totalRevenue.divide(new BigDecimal(orders.size()), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO);

        // 每日明细
        List<ReportDTO.DailyDetail> dailyDetails = new ArrayList<>();
        for (LocalDate d = startDate; !d.isAfter(endDate); d = d.plusDays(1)) {
            ReportDTO.DailyDetail detail = new ReportDTO.DailyDetail();
            detail.setDate(d.toString());
            String countSql = "SELECT COUNT(*) FROM orders WHERE status = 2 AND DATE(created_at) = ?";
            Integer count = jdbcTemplate.queryForObject(countSql, Integer.class, d.toString());
            detail.setOrders(count != null ? count : 0);

            String revenueSql = "SELECT COALESCE(SUM(actual_amount), 0) FROM orders WHERE status = 2 AND DATE(created_at) = ?";
            BigDecimal revenue = jdbcTemplate.queryForObject(revenueSql, BigDecimal.class, d.toString());
            detail.setRevenue(revenue != null ? revenue : BigDecimal.ZERO);
            dailyDetails.add(detail);
        }
        dto.setDailyDetails(dailyDetails);

        // 月销量排行
        String topSql = "SELECT product_name, SUM(quantity) as sales, SUM(subtotal) as revenue " +
                "FROM order_item WHERE DATE(created_at) BETWEEN ? AND ? " +
                "GROUP BY product_name ORDER BY sales DESC LIMIT 10";
        dto.setTopProducts(jdbcTemplate.queryForList(topSql, startDate.toString(), endDate.toString()));

        return dto;
    }
}