package com.client.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDto {
    private Long orderId;
    private Long productid;
    private int quantity;
    private double totalPrice;

    //product details
    private String productName;
    private double productPrice;
}
