package metier;

import entities.Product;
import java.util.List;

public interface ProductService {
    void save(Product product);
    void delete(Long id);
    Product findById(Long id);
    List<Product> findAll();
}