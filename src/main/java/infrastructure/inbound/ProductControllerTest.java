package infrastructure.inbound;

import application.ProductService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Utilidades de soporte para el controlador de productos, compilables en el
 * classpath principal. Las pruebas que requieren JUnit, Mockito o el contexto
 * de Spring viven en el arbol de pruebas (src/test/java) y no se mezclan aqui.
 */
public final class ProductControllerTest {

    private ProductControllerTest() {
    }

    public static ProductController controllerWith(ProductService productService) {
        return new ProductController(Objects.requireNonNull(productService, "productService"));
    }

    public static boolean isNonNegativePrice(BigDecimal price) {
        return price != null && price.signum() >= 0;
    }

    public static boolean isNonNegativeStock(int stock) {
        return stock >= 0;
    }

    public static boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    public static List<String> describeRejections(String name, BigDecimal price, int stock) {
        List<String> errors = new ArrayList<>();
        if (!isValidName(name)) {
            errors.add("El nombre del producto es obligatorio");
        }
        if (!isNonNegativePrice(price)) {
            errors.add("El precio no puede ser negativo ni nulo");
        }
        if (!isNonNegativeStock(stock)) {
            errors.add("El stock no puede ser negativo");
        }
        return List.copyOf(errors);
    }
}