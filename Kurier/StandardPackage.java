package Kurier;

public class StandardPackage extends Package{
    private double dystance;

    public StandardPackage(String code, String name, double weight, double baseCost, double dystance) {
        super(code, name, weight, baseCost);

        if (dystance <= 0){
            throw new IllegalArgumentException("Dystans musi być większy niż 0");
        }

        this.dystance = dystance;
    }

    @Override
    public double packagePrice() {
        return getBaseCost() + dystance * 0.50;
    }
}
