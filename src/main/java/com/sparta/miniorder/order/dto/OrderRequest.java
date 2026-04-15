package com.sparta.miniorder.order.dto;

import com.sparta.miniorder.product.entity.Product;
import lombok.Getter;

@Getter
public class OrderRequest {
    private Long productId;
}
