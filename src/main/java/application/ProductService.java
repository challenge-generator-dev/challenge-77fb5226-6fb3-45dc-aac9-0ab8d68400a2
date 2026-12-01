// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.Product;
import infrastructure.outbound.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

// Capa de aplicación: orquesta los casos de uso del catálogo de productos.
// El repositorio llega por constructor y es un puerto definido en infraestructura
// de salida; el registro del bean lo resuelve el escaneo de componentes de Spring.
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    public Product getProduct(Long id) {
      throw new UnsupportedOperationException("TODO(reto): getProduct");
    }

    public Product updateProduct(Long id, Product product) {
      throw new UnsupportedOperationException("TODO(reto): updateProduct");
    }

    public void deleteProduct(Long id) {
      throw new UnsupportedOperationException("TODO(reto): deleteProduct");
    }
}