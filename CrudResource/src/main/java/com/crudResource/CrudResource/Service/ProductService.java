package com.crudResource.CrudResource.Service;


import com.crudResource.CrudResource.DTO.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {


    Page<ProductDTO> getAllProducts(Pageable pageable);


    List<ProductDTO> getAllActiveProducts();


    ProductDTO getProductById(Long id);


    ProductDTO createProduct(ProductDTO productDTO);


    ProductDTO updateProduct(Long id, ProductDTO productDTO);


    void deleteProduct(Long id);


    Page<ProductDTO> searchProducts(String name, BigDecimal minPrice, BigDecimal maxPrice, Boolean active, Pageable pageable);


    boolean existsByName(String name);
}