package phattrienungdungvoij2ee.Bai6_SpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Product;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.repository.ProductRepository;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() { return productRepository.findAll(); }
    public void saveProduct(Product product) { productRepository.save(product); }
    public Product getProductById(Integer id) { return productRepository.findById(id).orElse(null); }
    public void deleteProductById(Integer id) { productRepository.deleteById(id); }
}