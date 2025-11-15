package Enums;

public enum Topping {
    // Meats are premium toppings
    PEPPERONI(ToppingCategory.MEAT),
    SAUSAGE(ToppingCategory.MEAT),
    HAM(ToppingCategory.MEAT),
    BACON(ToppingCategory.MEAT),
    CHICKEN(ToppingCategory.MEAT),
    MEATBALL(ToppingCategory.MEAT),
    // Regular toppings (included)
    ONIONS(ToppingCategory.REGULAR),
    MUSHROOMS(ToppingCategory.REGULAR),
    BELL_PEPPERS(ToppingCategory.REGULAR),
    OLIVES(ToppingCategory.REGULAR),
    TOMATOES(ToppingCategory.REGULAR),
    SPINACH(ToppingCategory.REGULAR),
    BASIL(ToppingCategory.REGULAR),
    PINEAPPLE(ToppingCategory.REGULAR),
    ANCHOVIES(ToppingCategory.REGULAR); // treat as regular here

    private final ToppingCategory category;
    Topping(ToppingCategory category) { this.category = category; }
    public ToppingCategory getCategory() { return category; }
    public boolean isMeat() { return category == ToppingCategory.MEAT; }
    public boolean isCheese() { return category == ToppingCategory.CHEESE; }
    public boolean isRegular() { return category == ToppingCategory.REGULAR; }
}
