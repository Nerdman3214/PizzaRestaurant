package Model;

import Enums.*;
import Enums.Size;

import java.util.*;

public class Pizza {
    private Size size;
    private CrustType crust;
    private boolean stuffedCrust;
    private List<Topping> regularToppings = new ArrayList<>(); // includes duplicates for extras
    private List<Topping> meats = new ArrayList<>(); // duplicates represent extras
    private List<Cheese> cheeses = new ArrayList<>(); // duplicates represent extra cheese
    private List<Sauce> sauces = new ArrayList<>();

    // If you want stuffed crust to cost extra, change this (default 0.0)
    public static final double STUFFED_CRUST_SURCHARGE = 0.0;

    public Pizza(Size size, CrustType crust) {
        this.size = size;
        this.crust = crust;
    }

    /* Adders */
    public void addMeat(Topping meat) { if (meat.isMeat()) meats.add(meat); else throw new IllegalArgumentException("Not a meat"); }
    public void addCheese(Cheese c) { cheeses.add(c); }
    public void addRegular(Topping t) { if (t.isRegular()) regularToppings.add(t); else throw new IllegalArgumentException("Not a regular topping"); }
    public void addSauce(Sauce s) { sauces.add(s); }
    public void setStuffedCrust(boolean val) { stuffedCrust = val; }

    /* Getters omitted for brevity in this snippet (add if needed) */

    /**
     * Price calculation logic:
     * - Base pizza price depends on size (8.50, 12.00, 16.50)
     * - For meats: first occurrence of each meat is charged at meatBasePrice; duplicates count as "extra meat" charged at meatExtraPrice per extra.
     *   (Example: if pepperoni appears twice, base price once + extra meat price once.)
     * - For cheeses: similar to meats using cheeseBase/cheeseExtra.
     * - Regular toppings and sauces are included (no cost).
     * - stuffed crust surcharge is optional (0 by default).
     */
    public double calculatePrice() {
        double total = 0.0;

        // base price
        total += size.getBasePrice();

        // compute meat charges
        Map<Topping, Integer> meatCounts = new HashMap<>();
        for (Topping m : meats) meatCounts.put(m, meatCounts.getOrDefault(m, 0) + 1);
        for (Map.Entry<Topping, Integer> e : meatCounts.entrySet()) {
            int count = e.getValue();
            if (count >= 1) {
                total += size.getMeatBasePrice();           // first instance
                if (count > 1) total += (count - 1) * size.getMeatExtraPrice(); // extras
            }
        }

        // compute cheese charges (cheese enum values present; duplicates represent extra cheese)
        Map<Cheese, Integer> cheeseCounts = new HashMap<>();
        for (Cheese c : cheeses) cheeseCounts.put(c, cheeseCounts.getOrDefault(c, 0) + 1);
        for (Map.Entry<Cheese, Integer> e : cheeseCounts.entrySet()) {
            int count = e.getValue();
            if (count >= 1) {
                total += size.getCheeseBasePrice();         // first instance of that cheese
                if (count > 1) total += (count - 1) * size.getCheeseExtraPrice();
            }
        }

        // stuffed crust surcharge (if desired)
        if (stuffedCrust) total += STUFFED_CRUST_SURCHARGE;

        return Math.round(total * 100.0) / 100.0; // round to 2 decimals
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s Pizza (%s)%n", size.name(), crust.name()));
        if (stuffedCrust) sb.append("  Stuffed crust\n");
        if (!meats.isEmpty()) sb.append("  Meats: ").append(meats).append("\n");
        if (!cheeses.isEmpty()) sb.append("  Cheeses: ").append(cheeses).append("\n");
        if (!regularToppings.isEmpty()) sb.append("  Toppings: ").append(regularToppings).append("\n");
        if (!sauces.isEmpty()) sb.append("  Sauces: ").append(sauces).append("\n");
        sb.append(String.format("  Price: $%.2f%n", calculatePrice()));
        return sb.toString();
    }
}
