package inventory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class DiscountCalculatorTest {

    private Product book;
    private Product electronics;


    @BeforeEach
    void setUp() {
        book = ProductFactory.createProduct("B001", "Test Book", "BOOK", 20.0, 10);
        electronics = ProductFactory.createProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
    }

    @Test
    void testStudentDiscountOnBooks() {
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(book, 2, "STUDENT");
        assertEquals(4.0, result.getDiscountAmount(), 0.001);
        assertTrue(result.getDescription().contains("Student discount 10% off books"));
    }

    @Test
    void testStudentDiscountOnElectronics() {
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(electronics, 2, "STUDENT");
        assertEquals(0.0, result.getDiscountAmount(), 0.001);
        assertTrue(result.getDescription().contains("Student discount only applies to books"));
    }

    @Test
    void testBulkDiscountValid() {
        DiscountCalculator.DiscountResult bookResult = DiscountCalculator.calculateDiscount(book, 5, "BULK");
        assertEquals(15.0, bookResult.getDiscountAmount(), 0.001);
        assertTrue(bookResult.getDescription().contains("Bulk discount: 15% off for 5+ items"));

        DiscountCalculator.DiscountResult electronicsResult = DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, electronicsResult.getDiscountAmount(), 0.001);
        assertTrue(electronicsResult.getDescription().contains("Bulk discount: 15% off for 5+ items"));
    }

    @Test
    void testBulkDiscountInvalid() {
            DiscountCalculator.DiscountResult bookResult = DiscountCalculator.calculateDiscount(book, 3, "BULK");
            assertEquals(0.0, bookResult.getDiscountAmount(), 0.001);
            assertTrue(bookResult.getDescription().contains("Bulk discount requires 5+ items"));
    }

    @Test
    void testNoDiscount() {
        DiscountCalculator.DiscountResult bookResult = DiscountCalculator.calculateDiscount(book, 2, "NONE");
        assertEquals(0.0, bookResult.getDiscountAmount(), 0.001);
        assertTrue(bookResult.getDescription().contains("No discount applied"));
    }

    @Test
    void testBoundaryConditions() {

        DiscountCalculator.DiscountResult bookBulk5 = DiscountCalculator.calculateDiscount(book, 5, "BULK");
        assertEquals(15.0, bookBulk5.getDiscountAmount(), 0.001);
        assertTrue(bookBulk5.getDescription().contains("Bulk discount: 15% off for 5+ items"));

        DiscountCalculator.DiscountResult electronicsBulk5 = DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, electronicsBulk5.getDiscountAmount(), 0.001);
        assertTrue(electronicsBulk5.getDescription().contains("Bulk discount: 15% off for 5+ items"));

        DiscountCalculator.DiscountResult bookStudent1 = DiscountCalculator.calculateDiscount(book, 1, "STUDENT");
        assertEquals(2.0, bookStudent1.getDiscountAmount(), 0.001);
        assertTrue(bookStudent1.getDescription().contains("Student discount 10% off books"));

        DiscountCalculator.DiscountResult largeElectronics = DiscountCalculator.calculateDiscount(electronics, 100, "BULK");
        assertEquals(100 * 100.0 * 0.15, largeElectronics.getDiscountAmount(), 0.001);
        assertTrue(largeElectronics.getDescription().contains("Bulk discount: 15% off for 5+ items"));
    }

    @Test
    void testDiscountCalculationAccuracy() {
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(book, 2, "STUDENT");
        assertEquals(4.0, result.getDiscountAmount(), 0.001);
        
        DiscountCalculator.DiscountResult bulkResult = DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, bulkResult.getDiscountAmount(), 0.001);
    }

}