package Kurier;

public abstract class Package {
    private final String code;
    private String name;
    private double weight;
    private double baseCost;
    private static int count = 0;

    public Package(String code, String name, double weight, double baseCost) {
        if (code == null || code.isBlank()){
            throw new IllegalArgumentException("Musi zostać przypisane kod do paczki");
        } if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Paczka musi mieć nazwę");
        } if (weight <= 0){
            throw new IllegalArgumentException("Paczka nie może ważyć 0kg");
        } if (baseCost <= 0) {
            throw new IllegalArgumentException("Bazowy koszt paczki nie może być 0");
        }

        this.code = code;
        this.name = name;
        this.weight = weight;
        this.baseCost = baseCost;
        count++;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public static int getCount() {
        return count;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public abstract double packagePrice();

    @Override
    public String toString() {
        return "[" + getCode() + "] " + name + ": " + weight + " kg";
    }
}
