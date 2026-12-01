package Serwis;

public class RentalOffice {
    private Vehicle[] vehicles;

    public RentalOffice(Vehicle[] vehicles) {
        this.vehicles = vehicles;
    }

    public void printOffer(Vehicle vehicle, int days){
        System.out.println(vehicle.toString() + " koszt wypożyczenia na: " + days + " dni: " + vehicle.calculateRentalCost(days));
    }
}
