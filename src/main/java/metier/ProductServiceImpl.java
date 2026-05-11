package metier;

import dao.IDao;
import entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional  // single transaction owner
public class ProductServiceImpl implements ProductService {

    @Autowired
    private IDao<Product> productDao;

    @Override
    public void save(Product product) {
        productDao.create(product);
    }

    @Override
    public void delete(Long id) {
        Product p = productDao.findById(id);
        if (p != null) productDao.delete(p);
    }

    @Override
    public Product findById(Long id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> findAll() {
        return productDao.findAll();
    }
}