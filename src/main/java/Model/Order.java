package Model;



import Enums.DrinkSize;
import Model.Pizza;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Order {
    private List<Pizza> pizzas = new LinkedList<>(); // newest entries first when printing
    private Map<DrinkSize, Integer> drinks = new EnumMap<>(DrinkSize.class);
    private int garlicKnotsCount = 0;

    public static final double GARLIC_KNOT_PRICE = 1.50;

    public Order() { /* empty */ }

    public void addPizza(Pizza p) { pizzas.add(0, p); } // newest first
    public void addDrink(DrinkSize size) { drinks.put(size, drinks.getOrDefault(size, 0) + 1); }
    public void addGarlicKnots(int count) { garlicKnotsCount += count; }
    public void cancel() { pizzas.clear(); drinks.clear(); garlicKnotsCount = 0; }

    public double calculateTotal() {
        double total = 0.0;
        for (Pizza p : pizzas) total += p.calculatePrice();
        for (Map.Entry<Enums.DrinkSize,Integer> e : drinks.entrySet()) {
            total += e.getKey().getPrice() * e.getValue();
        }
        total += garlicKnotsCount * GARLIC_KNOT_PRICE;
        return Math.round(total * 100.0) / 100.0;
    }

    public String getOrderDetailsText() {
        StringBuilder sb = new StringBuilder();
        sb.append("PIZZA-licious Order Receipt\n");
        sb.append("----------------------------\n");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        sb.append("Created: ").append(LocalDateTime.now().format(dtf)).append("\n\n");

        if (pizzas.isEmpty()) {
            sb.append("No pizzas ordered.\n");
        } else {
            sb.append("Pizzas:\n");
            for (Pizza p : pizzas) {
                sb.append(p.toString()).append("\n");
            }
        }

        if (!drinks.isEmpty()) {
            sb.append("Drinks:\n");
            drinks.forEach((k,v) -> sb.append(String.format("  %s x%d - $%.2f%n", k.name(), v, k.getPrice()*v)));
        }

        if (garlicKnotsCount > 0) sb.append(String.format("Garlic Knots x%d - $%.2f%n", garlicKnotsCount, garlicKnotsCount * GARLIC_KNOT_PRICE));

        sb.append("\nTotal: $").append(String.format("%.2f", calculateTotal())).append("\n");
        return sb.toString();
    }

    public Path writeReceiptToFile() throws IOException {
        DateTimeFormatter fileStamp = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String filename = LocalDateTime.now().format(fileStamp) + ".txt";
        Path receiptsDir = Paths.get("receipts");
        if (!Files.exists(receiptsDir)) Files.createDirectories(receiptsDir);
        Path file = receiptsDir.resolve(filename);
        Files.writeString(file, getOrderDetailsText());
        return file;
    }

    public boolean isEmpty() {
        return pizzas.isEmpty() && drinks.isEmpty() && garlicKnotsCount == 0;
    }
}
