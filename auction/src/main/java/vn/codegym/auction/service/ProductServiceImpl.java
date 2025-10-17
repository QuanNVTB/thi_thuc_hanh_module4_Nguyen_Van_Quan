package vn.codegym.auction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.codegym.auction.model.Product;
import vn.codegym.auction.repository.ProductRepository;

import java.util.List;
import java.util.Optional;
@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<Product> search(String name, Long minPrice, Long cid, Pageable pageable) {
        if (name != null && name.trim().isEmpty()) name = null;
        return productRepository.search(name, minPrice, cid, pageable);
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public void deleteAllByIds(List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            ids.forEach(productRepository::deleteById);
        }
    }
}