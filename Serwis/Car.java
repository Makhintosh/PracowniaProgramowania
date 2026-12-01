package Serwis;

public class Car extends Vehicle implements Servicable{
    private int seats;
    private boolean serviced = false;

    public Car(String brand, double dailyRate, int seats) {
        if (seats <= 0){
            throw new IllegalArgumentException("Liczba miejsc musi być większa od zera");
        }

        super(brand, dailyRate);
        this.seats = seats;
    }

    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0){
            throw new IllegalArgumentException("Liczba dni wynajmu musi być większa niż zero");
        }
        return getDailyRate() * days;
    }

    @Override
    public void performService() {
        if (serviced) {
            throw new IllegalArgumentException("Auto zostało już serwisowane");
        }

        serviced = true;
    }

    @Override
    public boolean isServiced() {
        return serviced;
    }
}
