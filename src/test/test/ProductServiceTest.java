package test;

import entities.Category;
import entities.Product;
import metier.ProductService;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = {TestHibernateConfig.class})
@Transactional
public class ProductServiceTest {

    @Autowired
    private ProductService productService;

    private Product makeProduct() {
        Category category = new Category("Electronics");
        return new Product("Laptop", 999.99, category);
    }

    @Test
    public void testSaveProduct() {
        Product p = makeProduct();
        productService.save(p);
        Assert.assertNotNull(p.getId());
    }

    @Test
    public void testFindAll() {
        productService.save(makeProduct());
        List<Product> products = productService.findAll();
        Assert.assertFalse(products.isEmpty());
    }

    @Test
    public void testDeleteProduct() {
        Product p = makeProduct();
        productService.save(p);
        Long id = p.getId();
        productService.delete(id);
        Assert.assertNull(productService.findById(id));
    }
}
