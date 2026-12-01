package Serwis;

public class ElectricScooter extends Vehicle{
    private int batteryPercent;

    public ElectricScooter(String brand, double dailyRate, int batteryPercent) {
        if (batteryPercent < 0 || batteryPercent > 100){
            throw new IllegalArgumentException("Bateria musi być pomiedzy 0-100");
        }

        super(brand, dailyRate);
        this.batteryPercent = batteryPercent;
    }


    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0){
            throw new IllegalArgumentException("Liczba dni wynajmu musi być większa niż zero");
        }
        return getDailyRate() * days * 0.8;
    }
}
