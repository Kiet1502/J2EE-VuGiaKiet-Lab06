package phattrienungdungvoij2ee.Bai6_SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}