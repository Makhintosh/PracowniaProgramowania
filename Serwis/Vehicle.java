package Serwis;

public abstract class Vehicle {
    private String brand;
    private double dailyRate;
    private static int totalVehicles = 0;

    public Vehicle(String brand, double dailyRate) {
        if (brand == null || brand.isBlank() || dailyRate <= 0){
            throw new IllegalArgumentException("Brand nie może być puste a dailyRate poniżej jeden");
        }

        this.brand = brand;
        this.dailyRate = dailyRate;
        totalVehicles++;
    }

    public String getBrand() {
        return brand;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public static int getTotalVehicles() {
        return totalVehicles;
    }

    public abstract double calculateRentalCost(int days);

    @Override
    public String toString() {
        return "Marka: " + getBrand() + ", stawka bazowa: " + getDailyRate() + " zł";
    }
}
