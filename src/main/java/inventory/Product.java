package inventory;

public class Product {

    private String id;
    private String name;
    private String type;
    private double price;
    private int quantity;

    /**
     * @param id - unique product identifier
     * @param name - product name
     * @param type - product category (BOOK or ELECTRONICS)
     * @param price - product price (must be non-negative)
     * @param quantity - stock quantity (must be non-negative)
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public Product(String id, String name, String type, double price, int quantity) {
        this.id = id;
        this.name = name;   
        this.type = type;
        if (price < 0 && quantity <0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative");
        }
        this.quantity = quantity;
    }

    /**
     * @param amount - quantity to sell
     * @return true if sale successful, false if insufficient stock
     */
    public boolean sell(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false; // Invalid amount or insufficient stock
        }
        quantity -= amount;
        return true;
    }

    /**
     * @param amount - quantity to add to stock
     */
    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to add must be positive");
        }
        quantity += amount;
    }

    /**
     * @return true if product has stock available
     */
    public boolean isInStock() {
        return quantity > 0;
    }

    /**
     * @return formatted string representation of the product
     */
    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', type='%s', price=%.2f, quantity=%d}", id, name, type, price, quantity);
    }
}