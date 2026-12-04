package org.example.ui;
import java.util.ArrayList;
import org.example.menu.*;
import org.example.order.Order;
import org.example.receipt.ReceiptManager;
import java.nio.file.Path;
import java.util.List;
import java.io.IOException;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;
    private ReceiptManager receiptManager = new ReceiptManager();

    private String[] breads = {"Japanese Milk Bread", "Butter Croissant", "Sourdough", "Brioche"};
    private String[] cheeses = {"Cheddar Cheese", "Swiss Cheese", "Mozzarella Cheese", "Provolone Cheese"};
    private String[] vegetables = {"Lettuce", "Tomatoes", "Cucumbers", "Red Onions", "Spinach", "Avocado", "Pickles", "Bell Peppers", "Arugula"};
    private String[] condiments = {"Japanese Mayo", "Spicy Mayo", "HoneyMustard", "Garlic Aioli", "Ranch", "Sriracha"};
    private String[] drinks = {"Classic Matcha", "Strawberry Matcha", "Blueberry Matcha", "Vanilla Matcha", "Brown Sugar Matcha", "Lavender Matcha", "Strawberry Lemonade"};
    private String[] desserts = {"Matcha Cookie", "Strawberry Mochi", "Matcha Brownie", "Matcha Donut"};

    private void printHeader(String title){
        String label = " ♡ " + title + " ♡ ";
        int space = Math.max(0,50 - label.length());
        int left = space / 2;
        int right = space - left;

        System.out.println();
        System.out.println("─".repeat(left) + label + "─".repeat(right));
    }

    public void homeScreen() {
        boolean running = true;
        while (running) {
            printHeader("The Little Matcha Club");

            System.out.println(" 1) New Order");
            System.out.println(" 2) View Past Receipts");
            System.out.println(" 0) Exit");

            switch (readNumber(0, 2)) {
                case 1:
                    order = new Order();
                    orderScreen();
                    break;
                case 2:
                    viewPastReceipts();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you, Matcha Bestie!");
                    break;
            }
        }
    }

    public void orderScreen() {
        boolean ordering = true;

        while (ordering) {
            printHeader("Your Order");
            order.displayOrder();

            System.out.println("1) Add Sandwich\n" + "2) Add Drink\n" + "3) Add Dessert\n" + "4) CheckOut\n" + "5) Signature Sandwiches\n" + "0) Cancel Order");

            switch (readNumber(0, 5)) {
                case 1:
                    addSandwich();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addSide();
                    break;
                case 4:
                    if (order.isEmpty()) {
                        System.out.println("Please add at least one item.");
                    } else if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 5:
                    addSignatureSandwich();
                    break;
                case 0:
                    order = null;
                    ordering = false;
                    System.out.println("Order canceled");
                    break;
            }
        }
    }

    public void addSandwich() {
        printHeader("Build Your Sandwich");

        String bread = choose("Choose your bread", breads);

        System.out.println("Sandwich: Small $3.50 | Medium $7.50 | Large $9.50");
        Size size = chooseSize();

        Sandwich sandwich = new Sandwich("Build Your Own Sandwich", bread, size);

        addAllToppings(sandwich);
        finishSandwich(sandwich);
        order.addItem(sandwich);
    }

    public void addSignatureSandwich() {
        printHeader("Signature Sandwiches");

        String[] signatures = {"Tokyo Club", "Golden Croissant", "Garden Club"};
        String name = choose("Choose a Signature sandwich", signatures);

        System.out.println("Sandwich: Small $3.50 | Medium $7.50 | Large $9.50");
        Size size = chooseSize();

        Sandwich sandwich;

        switch (name) {
            case "Tokyo Club":
                sandwich = new TokyoClub(size);
                break;
            case "Golden Croissant":
                sandwich = new GoldenCroissant(size);
                break;
            default:
                sandwich = new GardenClub(size);
                break;
        }
        System.out.println(sandwich.getDetails());
        System.out.println("Customize ingrdients?");
        System.out.println("1.) Yes");
        System.out.println("2.) No");

        if (readNumber(1, 2) == 1) {
            customizeSandwich(sandwich);
        }
        finishSandwich(sandwich);
        order.addItem(sandwich);
    }

    public void customizeSandwich(Sandwich sandwich) {
        boolean customizing = true;

        while (customizing) {
            printHeader("Customize Your Sandwich");

            System.out.println(sandwich.getDetails());
            System.out.println("1.) Add toppings or extras");
            System.out.println("2.) Remove toppings");
            System.out.println("0.) Done");

            switch (readNumber(0, 2)) {
                case 1:
                    addAllToppings(sandwich);
                    break;
                case 2:
                    System.out.println("Enter topping name to remove: ");
                    String name = scanner.nextLine().trim();

                    if (sandwich.hasTopping(name)) {
                        sandwich.removeTopping(name);
                    } else {
                        System.out.println("Topping not found.");
                    }
                    break;
                case 0:
                    customizing = false;
                    break;
            }
        }
    }

    private void addAllToppings(Sandwich sandwich) {
        addMeats(sandwich);
        addToppings(sandwich, "Cheeses ($0.75 each, $0.30 per extra portion)", cheeses, "PREMIUM");
        addToppings(sandwich, "Regular toppings (free)", vegetables, "REGULAR");
        addToppings(sandwich, "Condiments (free)", condiments, "CONDIMENT");
    }

    private void addMeats(Sandwich sandwich) {
        Meat[] meats = Meat.values();

        while (true) {
            printHeader("Choose Your Meat");
            System.out.println("Meats ($1.00 each, $0.50 per extra portion)");

            for (int i = 0; i < meats.length; i++) {
                System.out.println((i + 1) + ") " + meats[i].getName());
            }
            System.out.println("0.) Done");
            int choice = readNumber(0, meats.length);

            if (choice == 0) {
                return;
            }
            Meat meat = meats[choice - 1];
            int extras = readExtras(sandwich, meat.getName());

            if (sandwich.hasTopping(meat.getName())) {
                sandwich.addExtras(meat.getName(), extras);
            } else {
                sandwich.addTopping(new Topping(meat, extras));
            }
        }
    }

    private void addToppings(Sandwich sandwich, String title, String[] options, String type) {
        while (true) {
            printHeader(title);
            printOptions(options);
            System.out.println("0.) Done");

            int choice = readNumber(0, options.length);
            if (choice == 0) {
                return;
            }
            String name = options[choice - 1];
            int extras = readExtras(sandwich, name);

            if (sandwich.hasTopping(name)) {
                sandwich.addExtras(name, extras);
            } else {
                sandwich.addTopping(new Topping(name, type, extras));
            }
        }
    }

    private int readExtras(Sandwich sandwich, String name) {
        if (sandwich.hasTopping(name)) {
            System.out.println("Already added. How many additional portions?(0-10)");
        } else {
            System.out.println("How many extra portions? (0-10)");
        }
        return readNumber(0, 10);
    }

    private void finishSandwich(Sandwich sandwich) {
        printHeader("Finishing Touches");

        System.out.println("Would you like it toasted?");
        System.out.println("1.) Yes");
        System.out.println("2.) NO");
        sandwich.setToasted(readNumber(1, 2) == 1);

        String[] includedSides = {"Pickles", "Coleslaw", "None"};
        sandwich.setIncludedSide(choose("Choose an included side", includedSides));
    }

    public void addDrink() {
        printHeader("Matcha & Drinks");

        String name = choose("Choose your drink ($2 / $2.50 / $3)", drinks);
        order.addItem(new Drink(name, chooseSize()));
    }

    public void addSide() {
        printHeader("Desserts");
        String name = choose("Choose a dessert ($1.50)", desserts);
        order.addItem(new Side(name));
    }

    public boolean checkout() {
        while (true) {
            printHeader("Checkout");
            order.displayOrder();

            System.out.println("1.) Confirm Order");
            System.out.println("2.) Cancel Order");
            System.out.println("3.) Edit a Sandwich");

            switch (readNumber(1, 3)) {
                case 1:
                    try {
                        receiptManager.saveReceipt(order);
                        System.out.println("Thank you for your order!");
                        order = null;
                        return true;
                    } catch (IOException ex) {
                        System.out.println("Could not save receipt: " + ex.getMessage());
                        System.out.println("Your order is still available. Please try again");
                        return false;
                    }
                case 2:
                    order = null;
                    System.out.println("Order canceled.");
                    return true;
                case 3:
                    editSandwichInOrder();
                    break;
            }
        }
    }

    private void editSandwichInOrder() {
        printHeader("Edit a Sandwich");
        ArrayList<Sandwich> sandwiches = new ArrayList<>();

        for (int i = 0; i < order.getItemCount(); i++){
            MenuItem item = order.getItem(i);
            if (item instanceof Sandwich){
                sandwiches.add((Sandwich) item);
            }
        }
        if (sandwiches.isEmpty()){
            System.out.println(" There are no sandwiches in this order to edit.");
            return;
        }
        System.out.println("\nChoose the sandwich you want to edit.");

        for (int i = 0; i < sandwiches.size(); i++) {
            Sandwich sandwich = sandwiches.get(i);
            System.out.printf("%d) %s - $%.2f%n", i + 1, sandwich.getName(), sandwich.getPrice());
        }
        System.out.println("0) Back to Checkout");
        int choice = readNumber(0, sandwiches.size());

        if (choice == 0) {
            return;
        }
        customizeSandwich(sandwiches.get(choice - 1));
        System.out.println("  Sandwich updated ♡");
    }

    private Size chooseSize() {
        String size = choose("Choose a size", new String[]{"SMALL", "MEDIUM", "LARGE"});
        return Size.valueOf(size);
    }

    private String choose(String title, String[] options) {
        System.out.println(title);
        printOptions(options);
        return options[readNumber(1, options.length) - 1];
    }

    private void printOptions(String[] options) {
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
    }

    private int readNumber(int min, int max) {
        while (true) {
            System.out.print(" Your Choice: ");

            try {
                int number = Integer.parseInt(scanner.nextLine().trim());

                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException ex) {
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    private void viewPastReceipts() {
        printHeader("Past Receipts");
        try {
            List<Path> receipts = receiptManager.listReceipts();

            if (receipts.isEmpty()) {
                System.out.println("No saved receipts yet.");
                return;
            }

            for (int i = 0; i < receipts.size(); i++){
                System.out.println((i + 1) + ") " + receipts.get(i).getFileName());
            }
            System.out.println("0.) Back to Home");
            int choice = readNumber(0, receipts.size());

            if (choice == 0){
                return;
            }
            Path receipt = receipts.get(choice - 1);
            System.out.println("\n" + receiptManager.readReceipt(receipt));

            System.out.println("Press Enter to return to Home.");
            scanner.nextLine();
        }catch (IOException ex){
            System.out.println("Could not open receipts: " + ex.getMessage());
        }
    }
}