

import Enums.*;
import Model.*;

import java.util.*;
import java.nio.file.Path;
import java.io.IOException;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to PIZZA-licious!");
        boolean running = true;
        while (running) {
            System.out.println("\nHome Screen");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("> ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": handleNewOrder(); break;
                case "0": running = false; break;
                default: System.out.println("Invalid selection");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void handleNewOrder() {
        Order order = new Order();
        boolean inOrder = true;
        while (inOrder) {
            System.out.println("\nOrder Screen (newest entries first)");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("> ");
            String sel = scanner.nextLine().trim();
            switch (sel) {
                case "1": order.addPizza(buildPizzaInteractive()); break;
                case "2": addDrinkInteractive(order); break;
                case "3": addGarlicKnotsInteractive(order); break;
                case "4": checkout(order); inOrder = false; break;
                case "0": order.cancel(); inOrder = false; System.out.println("Order cancelled."); break;
                default: System.out.println("Invalid selection.");
            }
        }
    }

    private static Pizza buildPizzaInteractive() {
        System.out.println("Select pizza size:");
        for (Size s : Size.values()) System.out.println((s.ordinal()+1) + ") " + s.name() + " ("+ s.getInches()+"\")");
        System.out.print("> ");
        int sizeIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
        Size size = Size.values()[sizeIndex];

        System.out.println("Select crust type:");
        for (CrustType c : CrustType.values()) System.out.println((c.ordinal()+1) + ") " + c.name());
        System.out.print("> ");
        int crustIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
        CrustType crust = CrustType.values()[crustIndex];

        Pizza pizza = new Pizza(size, crust);

        // sauces
        System.out.println("Select sauces (comma-separated indices, blank for none):");
        Sauce[] sauces = Sauce.values();
        for (int i = 0; i < sauces.length; i++) System.out.println((i+1)+") "+sauces[i].name());
        System.out.print("> ");
        String sauceLine = scanner.nextLine().trim();
        if (!sauceLine.isBlank()) {
            for (String tok : sauceLine.split(",")) {
                int idx = Integer.parseInt(tok.trim()) - 1;
                pizza.addSauce(sauces[idx]);
            }
        }

        // meats
        System.out.println("Add meats (enter indices comma-separated; duplicates allowed for extra):");
        List<Topping> meatsList = new ArrayList<>();
        Topping[] toppings = Topping.values();
        for (int i = 0; i < toppings.length; i++) {
            if (toppings[i].isMeat()) System.out.println((i+1)+") "+toppings[i].name());
        }
        System.out.print("> ");
        String meatLine = scanner.nextLine().trim();
        if (!meatLine.isBlank()) {
            for (String tok : meatLine.split(",")) {
                int idx = Integer.parseInt(tok.trim()) - 1;
                pizza.addMeat(toppings[idx]);
            }
        }

        // cheeses
        System.out.println("Add cheeses (enter indices comma-separated; duplicates allowed for extra):");
        Cheese[] cheeseVals = Cheese.values();
        for (int i = 0; i < cheeseVals.length; i++) System.out.println((i+1)+") "+cheeseVals[i].name());
        System.out.print("> ");
        String cheeseLine = scanner.nextLine().trim();
        if (!cheeseLine.isBlank()) {
            for (String tok : cheeseLine.split(",")) {
                int idx = Integer.parseInt(tok.trim()) - 1;
                pizza.addCheese(cheeseVals[idx]);
            }
        }

        // regular toppings
        System.out.println("Add regular toppings (indices comma-separated; duplicates allowed):");
        for (int i = 0; i < toppings.length; i++) {
            if (toppings[i].isRegular()) System.out.println((i+1)+") "+toppings[i].name());
        }
        System.out.print("> ");
        String regLine = scanner.nextLine().trim();
        if (!regLine.isBlank()) {
            for (String tok : regLine.split(",")) {
                int idx = Integer.parseInt(tok.trim()) - 1;
                pizza.addRegular(toppings[idx]);
            }
        }

        System.out.print("Stuffed crust? (y/N): ");
        String stuffed = scanner.nextLine().trim();
        if (stuffed.equalsIgnoreCase("y")) pizza.setStuffedCrust(true);

        System.out.printf("Added pizza: %n%s", pizza.toString());
        return pizza;
    }

    private static void addDrinkInteractive(Order order) {
        System.out.println("Select drink size:");
        for (DrinkSize d : DrinkSize.values()) System.out.println((d.ordinal()+1)+") "+d.name()+" - $"+d.getPrice());
        System.out.print("> ");
        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        order.addDrink(DrinkSize.values()[idx]);
        System.out.println("Drink added.");
    }

    private static void addGarlicKnotsInteractive(Order order) {
        System.out.print("How many garlic knots? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        order.addGarlicKnots(count);
        System.out.println("Garlic knots added.");
    }

    private static void checkout(Order order) {
        System.out.println("\nCheckout");
        System.out.println(order.getOrderDetailsText());
        System.out.println("Confirm? (Y to confirm, any other key to cancel)");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            try {
                Path receipt = order.writeReceiptToFile();
                System.out.println("Order completed. Receipt saved: " + receipt.toString());
            } catch (IOException e) {
                System.out.println("Failed to write receipt: " + e.getMessage());
            }
        } else {
            System.out.println("Checkout cancelled. Order discarded.");
        }
    }
}
