package inventory;

import java.util.Scanner;

public class Main {

    private static InventoryManager manager;
    private static Scanner scanner;
    private static boolean running;
    public static void main(String[] args) {

        scanner = new Scanner(System.in);
        manager = new InventoryManager();
        running = true;
        System.out.println("Welcome to Inventory Management System!");
        loadSampleData();

        while (running) { 
            showMenu();
            int choice = getChoice();
            handleChoice(choice);
        }
    }


    private static void loadSampleData() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 8);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        manager.addProduct("E002", "Mouse", "ELECTRONICS", 25.99, 15);
    }

    private static void showMenu() {
        System.out.println("""
                           ==========MENU==========
                           Please, choice an option
                           1 for Add product
                           2 for View inventory
                           3 for Sell product
                           4 for Add stock
                           5 for View statistics
                           6 for Exit""");
    }

    /**
     * @return user's menu choice
     */
    private static int getChoice() {
        while (true) {
            System.out.println("Write the number choice");
            int choice = scanner.nextInt();
            if (choice>1 && choice<=6) {
                return choice;
            } else {
                System.out.println("Pls select a correct option");
            }
        }
    }

    /**
     * @param choice - user's selected option
     */
    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addProduct();
                break;
            case 2:
                manager.viewInventory();
                break;
            case 3:
                sellProduct();
                break;
            case 4:
                addStock();
                break;
            case 5:
                manager.viewStatistics();
                break;
            case 6:
                running = false;
                break;
            default:
                System.out.println("You entered an invalid number");
                break;
        }
    }


    private static void addProduct() {
        System.out.println("----------Adding product----------");

        System.out.println("Enter product Id: ");
        String id = scanner.nextLine();

        System.out.println("Enter product name: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Invalid name input");
            return;
        }

        System.out.println("Enter product type (BOOK or ELECTRONICS): ");
        String type = scanner.nextLine();

        System.out.println("Enter product price: ");
        double price = scanner.nextDouble();

        System.out.println("Enter product quantity: ");
        int quantity = scanner.nextInt();
        if (quantity<0) {
            System.out.println("Quantity must be positive");
        }
        manager.addProduct(id, name, type, price, quantity);
    }


    private static void sellProduct() {

        System.out.println("----------Selling product----------");
        System.out.println("Enter product Id: ");
        String id = scanner.nextLine();
        System.out.println("Enter quantity to sell: ");
        int quantity = scanner.nextInt();
        System.out.println("Enter discount type (STUDENT, BULK, NONE): ");
        String discountType = scanner.nextLine();

        manager.sellProduct(id, quantity, discountType);
    }


    private static void addStock() {
        System.out.println("----------Adding stock----------");
        System.out.println("Enter product Id: ");
        String id = scanner.nextLine();
        System.out.println("Enter quantity to add: ");
        int quantity = scanner.nextInt();

        manager.addStock(id, quantity);
    }

}