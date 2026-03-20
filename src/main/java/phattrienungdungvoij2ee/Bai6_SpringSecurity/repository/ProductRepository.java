package phattrienungdungvoij2ee.Bai6_SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}