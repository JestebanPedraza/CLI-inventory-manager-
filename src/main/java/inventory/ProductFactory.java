package inventory;

public class ProductFactory {
    public static final String BOOK_TYPE = "BOOK";
    public static final String ELECTRONICS_TYPE = "ELECTRONICS";

    /**
     * @param id - product identifier
     * @param name - product name
     * @param type - product type (must be BOOK or ELECTRONICS)
     * @param price - product price (must meet minimum requirements)
     * @param quantity - initial stock quantity
     * @return new Product instance
     * @throws IllegalArgumentException if validation fails
     */
    public static Product createProduct(String id, String name, String type, double price, int quantity) {
        validateId(id);
        validateName(name);
        validateQuantity(quantity);
        validateType(type);
        validateBusinessRules(type, price);
        return new Product(id, name, type, price, quantity);
    }

    
    private static boolean isValidProductType(String type){
        return type != null && (BOOK_TYPE.equalsIgnoreCase(type) || ELECTRONICS_TYPE.equalsIgnoreCase(type));
    }

    private static void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid product ID: cannot be empty or whitespace");
        }
    }

    private static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid product name: cannot be empty or whitespace");
        }
    }

    private static void validateQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative. Provided: " + quantity);
        }
    }

    private static void validateType(String type) {
        if (!isValidProductType(type)) {
            throw new IllegalArgumentException("Invalid product type: " + type + ". Must be '" + BOOK_TYPE + "' or '" + ELECTRONICS_TYPE + "'.");
        }
    }

    private static void validateBusinessRules(String type, double price) {
        if (BOOK_TYPE.equalsIgnoreCase(type) && price < 5.00) {
            throw new IllegalArgumentException("Price for BOOK must be at least $5.00. Provided: $" + price);
        }
        if (ELECTRONICS_TYPE.equalsIgnoreCase(type) && price < 10.00) {
            throw new IllegalArgumentException("Price for ELECTRONICS must be at least $10.00. Provided: $" + price);
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative. Provided: $" + price);
        }
     }
}