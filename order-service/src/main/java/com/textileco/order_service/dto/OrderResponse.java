package com.textileco.order_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private Long productId;
    private String customerName;
    private Integer quantity;
    private LocalDateTime orderDate;
}