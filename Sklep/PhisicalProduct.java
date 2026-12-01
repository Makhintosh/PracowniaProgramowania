package Sklep;

public class PhisicalProduct extends Product implements Discountable{
    private double weight;

    public PhisicalProduct(String sku, String name, double basePrice, double weight) {
        super(sku, name, basePrice);

        if (weight < 0){
            throw new IllegalArgumentException("Niepoprawna waga");
        }

        this.weight = weight;
    }

    @Override
    public double calculateFinalPrice() {
        if (weight <= 5.0){
            return basePrice + 15.00;
        } else {
            return basePrice + 30.00;
        }
    }

    @Override
    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 50){
            throw new IllegalArgumentException("Niepoprawna wartość zniżki");
        }

        return calculateFinalPrice() * (1 - percent / 100.0);
    }
}
