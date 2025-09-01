package com.crudResource.CrudResource.Repository;


import com.crudResource.CrudResource.Entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    List<Product> findByActiveTrue();


    List<Product> findByNameContainingIgnoreCase(String name);


    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);


    List<Product> findByStockQuantityGreaterThan(Integer quantity);


    @Query("SELECT p FROM Product p WHERE " +
            "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
            "(:active IS NULL OR p.active = :active)")
    Page<Product> findProductsByCriteria(
            @Param("name") String name,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("active") Boolean active,
            Pageable pageable);


    boolean existsByNameIgnoreCase(String name);


    Optional<Product> findByIdAndActiveTrue(Long id);
}
