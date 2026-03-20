package com.craft.service.impl;

import com.craft.entity.Product;
import com.craft.mapper.ProductMapper;
import com.craft.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<Product> getAllProducts() {
        return productMapper.findAllAvailable();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productMapper.findByCategory(category);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        return productMapper.searchProducts(keyword);
    }

    @Override
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productMapper.findByPriceRange(minPrice, maxPrice);
    }

    @Override
    public Product getProductDetail(Integer productId) {
        return productMapper.findById(productId);
    }

    @Override
    public List<Product> getRecommendedProducts() {
        return productMapper.findRecommended();
    }
}