package com.textileco.order_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    private Long productId;
    private String customerName;
    private Integer quantity;
}