package com.craft.service;

import com.craft.entity.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    // 获取所有商品
    List<Product> getAllProducts();

    // 根据分类获取商品
    List<Product> getProductsByCategory(String category);

    // 搜索商品
    List<Product> searchProducts(String keyword);

    // 根据价格区间查询
    List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    // 获取商品详情
    Product getProductDetail(Integer productId);

    // 获取推荐商品
    List<Product> getRecommendedProducts();
}