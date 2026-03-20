package com.craft.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product {
    private Integer productId;
    private String productName;
    private BigDecimal price;
    private Integer stock;
    private String imageUrl;
    private String description;
    private String category;
    private Integer merchantId;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联字段（用于显示商家名称）
    private String merchantName;
}