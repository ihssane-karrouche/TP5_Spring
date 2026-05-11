import entities.Product;
import metier.ProductService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class)) {
            ProductService productService = context.getBean(ProductService.class);

            Product product = new Product();
            product.setName("Produit 1");
            product.setPrice(100.0);

            productService.save(product);

            System.out.println("Produit sauvegarde : " + product.getName());
            System.out.println("Nombre de produits : " + productService.findAll().size());
        }
    }
}
