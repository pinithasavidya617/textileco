package com.textileco.product_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    private Long id;
    private String name;
    private String fabricType;
    private String color;
    private Double price;
    private Integer stock;
}