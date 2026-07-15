package com.tea.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateOrderDTO {
    private List<OrderItemDTO> items;
    private String paymentMethod;
    private String customerName;
    private String customerPhone;
    private String remark;
    private BigDecimal discountAmount;

    @Data
    public static class OrderItemDTO {
        private Integer productId;
        private String productName;
        private String spec;
        private String sugarLevel;
        private Integer quantity;
        private BigDecimal unitPrice;
        private List<ToppingDTO> toppings;
    }

    @Data
    public static class ToppingDTO {
        private Integer id;
        private String name;
        private BigDecimal price;
    }
}