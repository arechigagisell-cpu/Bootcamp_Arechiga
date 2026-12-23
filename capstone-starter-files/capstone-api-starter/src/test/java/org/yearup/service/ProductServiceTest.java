package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ProductServiceTest {
    @Test
    void searchShouldReturnAllProducts()
    {
        // Arrange
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductService productService = new ProductService(productRepository);

        Product product1 = new Product();
        product1.setName("White T-Shirt");
        product1.setFeatured(true);

        Product product2 = new Product();
        product2.setName("Pink Hoodie");
        product2.setFeatured(false);

        when(productRepository.findAll())
                .thenReturn(List.of(product1, product2));

        // Act
        List<Product> results = productService.search(null, null, null, null);

        // Assert
        assertEquals(2, results.size());
    }
}
