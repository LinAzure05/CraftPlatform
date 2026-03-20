package com.craft.mapper;

import com.craft.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.math.BigDecimal;

@Mapper
public interface ProductMapper {
    // 查询所有上架商品
    List<Product> findAllAvailable();

    // 根据分类查询商品
    List<Product> findByCategory(@Param("category") String category);

    // 根据关键词搜索商品
    List<Product> searchProducts(@Param("keyword") String keyword);

    // 根据价格区间查询
    List<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice,
                                   @Param("maxPrice") BigDecimal maxPrice);

    // 根据商品ID查询详情
    Product findById(@Param("productId") Integer productId);

    // 查询推荐商品（热销商品）
    List<Product> findRecommended();
}