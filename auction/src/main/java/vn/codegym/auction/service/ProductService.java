package vn.codegym.auction.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.codegym.auction.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Page<Product> search(String name, Long minPrice, Long cid, Pageable pageable);
    Product save(Product product);
    Optional<Product> findById(Long id);
    void deleteById(Long id);
    void deleteAllByIds(List<Long> ids);
}
