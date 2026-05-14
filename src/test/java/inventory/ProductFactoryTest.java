package inventory;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class ProductFactoryTest {

    @Test
    void testCreateValidBook() {
        Product book = ProductFactory.createProduct("B001", "Java Programming", "BOOK", 45.00, 10);
        assertNotNull(book);
        assertEquals("B001", book.getId());
        assertEquals("Java Programming", book.getName());
        assertEquals("BOOK", book.getType());
        assertEquals(45.00, book.getPrice());
        assertEquals(10, book.getQuantity());
    }

    @Test
    void testCreateValidElectronics() {
        Product electronics = ProductFactory.createProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        assertNotNull(electronics);
        assertEquals("E001", electronics.getId());
        assertEquals("Laptop", electronics.getName());
        assertEquals("ELECTRONICS", electronics.getType());
        assertEquals(999.99, electronics.getPrice());
        assertEquals(5, electronics.getQuantity());
    }

    @Test
    void testBookMinimumPriceValidation() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("B002", "Cheap Book", "BOOK", 4.99, 10);
        });

        String expectedMessage = "Price for BOOK must be at least $5.00.";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage), "El mensaje de error no es el esperado");

    }

    @Test
    void testElectronicsMinimumPriceValidation() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("E002", "Cheap Gadget", "ELECTRONICS", 9.99, 5);
        });

        String expectedMessage = "Price for ELECTRONICS must be at least $10.00.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "El mensaje de error no es el esperado");
    }


    @Test
    void testInvalidProductType() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("X001", "Unknown Product", "INVALID_TYPE", 50.00, 5);
        });
        String expectedMessage = "Invalid product type: INVALID_TYPE";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "El mensaje de error no es el esperado");
    }

    @Test
    void testBoundaryConditions() {
        assertDoesNotThrow(() -> {
            Product book = ProductFactory.createProduct("B003", "Boundary Book", "BOOK", 5.00, 10);
            assertNotNull(book);
            assertEquals(5.00, book.getPrice());

            Product electronics = ProductFactory.createProduct("E003", "Boundary Gadget", "ELECTRONICS", 10.00, 5);
            assertNotNull(electronics);
            assertEquals(10.00, electronics.getPrice());
        });
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void testNullParameters(String invalidId) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct(invalidId, "Test Product", "BOOK", 10.00, 5);
        });
        String expectedMessage = "Invalid product ID";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "El mensaje de error no es el esperado");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void shouldThrowExceptionWhenNameIsInvalid(String invalidName) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> 
            ProductFactory.createProduct("B001", invalidName, "BOOK", 10.00, 5)
        );
        assertTrue(exception.getMessage().contains("Invalid product name"));
    }


    @Test
    void shouldThrowExceptionWhenQuantityIsNegative() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> 
            ProductFactory.createProduct("B001", "Product", "BOOK", 10.00, -1)
        );
        assertTrue(exception.getMessage().contains("Quantity cannot be negative"));
    }

    
}