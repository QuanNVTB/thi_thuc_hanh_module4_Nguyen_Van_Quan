package vn.codegym.auction.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.codegym.auction.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT p FROM Product p WHERE " +
            "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%',:name,'%'))) " +
            "AND (:minPrice IS NULL OR p.price >= :minPrice) " +
            "AND (:cid IS NULL OR p.category.id = :cid)")
    Page<Product> search(@Param("name") String name,
                         @Param("minPrice") Long minPrice,
                         @Param("cid") Long cid,
                         Pageable pageable);
}
