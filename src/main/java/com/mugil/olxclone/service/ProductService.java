package com.mugil.olxclone.service;

import com.mugil.olxclone.dto.ProductRequestDTO;
import com.mugil.olxclone.entity.Product;
import java.util.List;

public interface ProductService {

    Product addProduct(ProductRequestDTO dto);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    List<Product> searchByKeyword(String keyword);

    List<Product> filterByCategory(String category);

    List<Product> getProductsByUser(Long userId);

    void deleteProduct(Long id);
}