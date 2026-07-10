package com.trueshade.repository;

import com.trueshade.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByBrandId(Long brandId);

    @Query("""
            select p from Product p
            where lower(p.name) like lower(concat('%', :query, '%'))
               or lower(p.brand.name) like lower(concat('%', :query, '%'))
               or lower(p.category) like lower(concat('%', :query, '%'))
            """)
    List<Product> search(@Param("query") String query);

    @Query("""
            select p from Product p
            where p.brand.id = :brandId
              and (
                lower(p.name) like lower(concat('%', :query, '%'))
                or lower(p.category) like lower(concat('%', :query, '%'))
              )
            """)
    List<Product> searchByBrand(@Param("brandId") Long brandId, @Param("query") String query);
}
