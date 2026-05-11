package metier;

import entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class ProductDao {

    public void save(Product product) {
    }

    public List<Product> findAll() {
        return List.of();
    }

    public Product findById(Long id) {
        return null;
    }

    public void delete(Long id) {
    }
}
