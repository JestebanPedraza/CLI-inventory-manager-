package inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryManager {

    private Map<String, Product> products;

    public InventoryManager() {
        this.products = new HashMap<>();
    }

    /**
     * @param id - product identifier
     * @param name - product name
     * @param type - product type
     * @param price - product price
     * @param quantity - initial quantity
     */
    public void addProduct(String id, String name, String type, double price, int quantity) {

        Product product = ProductFactory.createProduct(id, name, type, price, quantity);
        products.put(id, product);
        System.out.println("Product added successfully" + product);

    }

    /**
     * @param id - product identifier
     * @param quantity - quantity to sell
     * @param discountType - type of discount to apply
     */
    public void sellProduct(String id, int quantity, String discountType) {

        Product product = products.get(id);
        if (product == null) {
            throw new IllegalArgumentException("Product not found: " + id);
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity: Must be greater than zero. Provided: " + quantity);
        }
        if (!product.isInStock() || product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Out of stock: Current stock is " + product.getQuantity());
        }

        DiscountCalculator.DiscountResult discount = DiscountCalculator.calculateDiscount(product, quantity, discountType);
        double totalPrice = product.getPrice() * quantity;
        double finalPrice = totalPrice - discount.getDiscountAmount();

        product.sell(quantity);

        System.out.printf("Sale completed:%n");
        System.out.printf("Product: %s%n", product.getName());
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Original Price: $%.2f%n", totalPrice);
        System.out.printf("Discount: $%.2f (%s)%n", discount.getDiscountAmount(), discount.getDescription());
        System.out.printf("Final Price: $%.2f%n", finalPrice);
    }

    /**
     * @param id - product identifier
     * @param quantity - quantity to add
     */
    public void addStock(String id, int quantity) {
        Product product = products.get(id);

        if (product == null) {
            throw new IllegalArgumentException("Product not found: " + id);
        }

        product.addStock(quantity);
        System.out.println(quantity + "units were added to " + id + "product.");
        System.out.println("Total product stock: " + product.getQuantity());
    }

    public void viewInventory() {
        if (products.isEmpty()) {
            System.out.println("This inventory has no products");
        } 
        System.out.println("Inventory: ");
        for (Product product : products.values()) {
            product.toString();
        }
    }

    /**
     * @return total value of all products
     */
    public double getInventoryValue() {
        double acum = 0;
        for (Product product : products.values()) {
            acum += product.getPrice()*product.getQuantity();
        }
        return acum; 
    }

    /**
     * @param threshold - minimum stock level
     * @return list of products below threshold
     */
    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStockProducts = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.isInStock() && product.getQuantity() <= threshold) {
                lowStockProducts.add(product);
            }
        }
        // Versión moderna:    
        // return products.values().stream()
        //             .filter(product -> product.isInStock() && product.getQuantity() <= threshold)
        //             .toList();
        return lowStockProducts; 
    }

    public void viewStatistics() {
        int totalProducts = products.values().stream()
                                        .mapToInt(product -> product.getQuantity())
                                        .sum();
        System.out.println("=========== Inventory Statistics ===========");
        System.out.println("Total products quantity: " + totalProducts);
        System.out.println("Total inventory value: " + getInventoryValue());
        System.out.println("Products with low stock");
        getLowStockProducts(3).forEach(p -> System.out.println("Product: " + p.getName() +" - Stock: "+p.getQuantity()));
    }

    public Product getProduct(String id) {
        return products.get(id);
    }

}