package inventory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class InventoryManagerTest {

    private InventoryManager manager;


    @BeforeEach
    void setUp() {
        manager = new InventoryManager();
    }


    @Test
    void testAddProduct() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        Product product = manager.getProduct("B001");
        assertNotNull(product);
        assertEquals("B001", product.getId());
        assertEquals("Java Programming", product.getName());
        assertEquals("BOOK", product.getType());
        assertEquals(29.99, product.getPrice(), 0.001);
        assertEquals(10, product.getQuantity());
    }


    @Test
    void testAddInvalidProduct() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            manager.addProduct("B002", "Cheap Book", "BOOK", -4.99, 10);
        });
        assertTrue(exception.getMessage().contains("Price"), "El mensaje debería mencionar el precio inválido");
        Product product = manager.getProduct("B002");
        assertNull(product, "El producto no debería haberse añadido al inventario");

    }

    @Test
    void testSellProduct() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.sellProduct("B001", 2, "STUDENT");
        Product product = manager.getProduct("B001");
        assertNotNull(product);
        assertEquals(8, product.getQuantity(), "La cantidad debería haberse reducido correctamente");

        manager.sellProduct("B001", 5, "BULK");
        assertEquals(3, product.getQuantity(), "La cantidad debería haberse reducido correctamente con descuento por volumen");

        manager.sellProduct("B001", 3, "NONE");
        assertEquals(0, product.getQuantity(), "La cantidad debería haberse reducido a cero sin descuento");
    }

    @Test
    void testSellInsufficientStock() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 2);


        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            manager.sellProduct("B001", 5, "NONE");
        });

        assertTrue(exception.getMessage().contains("Out of stock"), 
                "El mensaje debería indicar que no hay stock suficiente");

        Product product = manager.getProduct("B001");
        assertNotNull(product);
        assertEquals(2, product.getQuantity(), 
            "La cantidad debería permanecer sin cambios cuando la venta falla");
    }

    @Test
    void testAddStock() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 2);
        manager.addStock("B001", 5);
        Product product = manager.getProduct("B001");
        assertNotNull(product);
        assertEquals(7, product.getQuantity(), "La cantidad debería haberse incrementado correctamente");
    }


    @Test
    void testInventoryValue() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 2); // Total: 59.98
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 1); // Total: 999.99
        double expectedValue = 59.98 + 999.99;
        assertEquals(expectedValue, manager.getInventoryValue(), 0.001, "El valor total del inventario debería ser correcto");
    }


    @Test
    void testLowStockProducts() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 2);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 1);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 10);
        List<Product> lowStock = manager.getLowStockProducts(3);
        assertEquals(2, lowStock.size(), "Debería haber 2 productos con stock bajo");
    }


    @Test
    void testNonExistentProduct() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            manager.sellProduct("NON_EXISTENT", 1, "NONE");
        }, "Debería fallar al intentar vender un producto que no existe");
        assertTrue(exception.getMessage().contains("Product not found"), "El mensaje debería mencionar que el producto no existe");
        
       
        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> {
            manager.addStock("NON_EXISTENT", 5);
        }, "Debería fallar al intentar añadir stock a un producto inexistente");
        assertTrue(exception2.getMessage().contains("Product not found"), "El mensaje debería mencionar que el producto no existe");

        Product product = manager.getProduct("NON_EXISTENT");
        assertNull(product, "El producto realmente no debe existir en el sistema");

    }

    @Test
    void testCompleteWorkflow() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 5);
        manager.sellProduct("B001", 2, "STUDENT");

        Product product = manager.getProduct("B001");
        assertNotNull(product);
        assertEquals(3, product.getQuantity(), "La cantidad debería haberse reducido correctamente");

        manager.addStock("B001", 4);
        assertEquals(7, product.getQuantity(), "La cantidad debería haberse incrementada correctamente");

        double inventoryValue = manager.getInventoryValue();
        assertEquals(7 * 29.99, inventoryValue, 0.001, "El valor del inventario debería reflejar los cambios en stock");

        List<Product> lowStock = manager.getLowStockProducts(3);
        assertEquals(0, lowStock.size(), "No debería haber productos con stock bajo");
    }

    // TODO: Add more tests as needed
    // - Test edge cases (zero quantities, etc.)
    // - Test concurrent modifications
    // - Test with large inventories

    @Test
    void testEdgeCases() {
        manager.addProduct("E001", "Edge Product", "ELECTRONICS", 100.0, 1);
        
        // Vender exactamente lo que hay (llegar a cero)
        manager.sellProduct("E001", 1, "NONE");
        assertEquals(0, manager.getProduct("E001").getQuantity(), "El stock debería ser cero");
        
        // Intentar vender cuando el stock es cero
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            manager.sellProduct("E001", 1, "NONE");
        }, "No debería poder vender si el stock es 0");
        assertTrue(exception.getMessage().contains("Out of stock"), "El mensaje debería mencionar que no hay suficiente stock");

        // Intentar vender cantidad cero o negativa
        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> manager.sellProduct("E001", 0, "NONE"));
        assertTrue(exception2.getMessage().contains("Invalid quantity"), "El mensaje debería mencionar que la cantidad no es válida");

        IllegalArgumentException exception3 = assertThrows(IllegalArgumentException.class, () -> manager.sellProduct("E001", -5, "NONE"));
        assertTrue(exception3.getMessage().contains("Invalid quantity"), "El mensaje debería mencionar que la cantidad no es válida");
    }

    // @Test
    // void testConcurrentModifications() throws InterruptedException {
    //     manager.addProduct("C001", "Concurrent Item", "BOOK", 10.0, 1000);
    //     int numberOfThreads = 10;
    //     int salesPerThread = 50;

    //     // Creamos un pool de hilos para simular ventas simultáneas
    //     ExecutorService service = Executors.newFixedThreadPool(numberOfThreads);
    //     CountDownLatch latch = new CountDownLatch(numberOfThreads);

    //     for (int i = 0; i < numberOfThreads; i++) {
    //         service.execute(() -> {
    //             for (int j = 0; j < salesPerThread; j++) {
    //                 manager.sellProduct("C001", 1, "NONE");
    //             }
    //             latch.countDown();
    //         });
    //     }

    //     latch.await(); // Esperamos a que todos los hilos terminen
    //     service.shutdown();

    //     // 1000 - (10 hilos * 50 ventas) = 500
    //     assertEquals(500, manager.getProduct("C001").getQuantity(), 
    //         "El stock final debe ser exacto a pesar de la concurrencia");
    // }

    // @Test
    // void testLargeInventoryPerformance() {
    //     int largeNumber = 100_000;
        
    //     // Medimos el tiempo de inserción masiva
    //     long startTime = System.currentTimeMillis();
    //     for (int i = 0; i < largeNumber; i++) {
    //         manager.addProduct("P" + i, "Product " + i, "GENERAL", 1.0, 10);
    //     }
    //     long endTime = System.currentTimeMillis();
        
    //     System.out.println("Tiempo para insertar " + largeNumber + " productos: " + (endTime - startTime) + "ms");
        
    //     // Verificamos que las estadísticas sigan funcionando rápido
    //     assertNotNull(manager.getInventoryValue());
    //     assertEquals(largeNumber, manager.getLowStockProducts(100).size()); // Todos tienen 10, así que todos son low stock
    // }

}