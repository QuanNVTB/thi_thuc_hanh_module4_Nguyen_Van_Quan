package vn.codegym.auction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.codegym.auction.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
