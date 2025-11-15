package Enums;

public enum Size {
    SIZE_8(8, 8.50, 1.00, 0.50, 0.75, 0.30),   // basePrice, meatBase, meatExtra, cheeseBase, cheeseExtra
    SIZE_12(12, 12.00, 2.00, 1.00, 1.50, 0.60),
    SIZE_16(16, 16.50, 3.00, 1.50, 2.25, 0.90);

    private final int inches;
    private final double basePrice;
    private final double meatBase;
    private final double meatExtra;
    private final double cheeseBase;
    private final double cheeseExtra;

    Size(int inches, double basePrice, double meatBase, double meatExtra, double cheeseBase, double cheeseExtra) {
        this.inches = inches;
        this.basePrice = basePrice;
        this.meatBase = meatBase;
        this.meatExtra = meatExtra;
        this.cheeseBase = cheeseBase;
        this.cheeseExtra = cheeseExtra;
    }

    public int getInches() { return inches; }
    public double getBasePrice() { return basePrice; }
    public double getMeatBasePrice() { return meatBase; }
    public double getMeatExtraPrice() { return meatExtra; }
    public double getCheeseBasePrice() { return cheeseBase; }
    public double getCheeseExtraPrice() { return cheeseExtra; }
}
