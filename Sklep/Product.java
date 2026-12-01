package Sklep;

public abstract class Product {
    private final String sku;
    private String name;
    protected double basePrice;
    private static int createdProducts = 0;

    public Product(String sku, String name, double basePrice) {
        if (sku == null || sku.isBlank() || name == null || name.isBlank() || basePrice <= 0){
            throw new IllegalArgumentException("Sku oraz Name nie może być puste a basePrice nie może być mniejsze od jeden");
        }

        this.sku = sku;
        this.name = name;
        this.basePrice = basePrice;

        createdProducts++;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public static int getCreatedProducts() {
        return createdProducts;
    }

    public abstract double calculateFinalPrice();

    public double calculateFinalPrice(int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("Wprowadź poprawną ilość");
        }
        return calculateFinalPrice() * quantity;
    }

    @Override
    public String toString() {
        return "[" + sku + "] " + name + " - cena bazowa: " + basePrice + " zł";
    }
}
