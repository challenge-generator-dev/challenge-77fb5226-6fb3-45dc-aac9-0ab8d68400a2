package infrastructure.inbound;

import application.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Prueba de capa web: vive en src/test/java porque usa dependencias de scope test
// (JUnit, Mockito, spring-test), que no están en el classpath de src/main/java.
@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @SpringBootConfiguration
    @EnableAutoConfiguration
    static class TestApp {
    }

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createProduct_ValidProduct_Returns201() throws Exception {
        Product validProduct = new Product(
            null,
            "Laptop",
            "Una laptop de alta gama",
            new BigDecimal("1500.00"),
            10,
            "Electrónica"
        );

        Product savedProduct = new Product(
            1L,
            "Laptop",
            "Una laptop de alta gama",
            new BigDecimal("1500.00"),
            10,
            "Electrónica"
        );

        when(productService.createProduct(any(Product.class))).thenReturn(savedProduct);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validProduct)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Laptop"));
    }

    @Test
    void createProduct_InvalidProduct_Returns400() throws Exception {
        Product invalidProduct = new Product(
            null,
            null,
            "Descripción",
            new BigDecimal("1500.00"),
            10,
            "Electrónica"
        );

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidProduct)))
            .andExpect(status().isBadRequest());
    }
}