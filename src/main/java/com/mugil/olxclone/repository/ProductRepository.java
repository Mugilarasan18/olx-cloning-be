package com.mugil.olxclone.repository;

import com.mugil.olxclone.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByLocation(String location);

    List<Product> findByTitleContainingIgnoreCase(String keyword);

    List<Product> findByUserId(Long userId);
}