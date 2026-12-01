package Sklep;

public interface Discountable {
    double applyDiscount(double percent);

    default double applyStandardDiscount() {
        return applyDiscount(10.00);
    }
}
