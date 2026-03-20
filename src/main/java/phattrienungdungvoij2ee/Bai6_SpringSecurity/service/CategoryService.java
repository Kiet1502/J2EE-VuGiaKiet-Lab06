package phattrienungdungvoij2ee.Bai6_SpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Category;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.repository.CategoryRepository;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}