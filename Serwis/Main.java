package Serwis;

public class Main {
    static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("Toyota", 250, 5),
                new Car("Skoda", 300, 7),
                new ElectricScooter("Kukirin", 50, 67)
        };

        RentalOffice rental = new RentalOffice(vehicles);

        for (Vehicle vehicle : vehicles){
            rental.printOffer(vehicle, 3);
            if (vehicle instanceof Servicable s){
                s.performService();
            }
        }

        Servicable servicable = new Servicable() {
            private boolean service = false;

            @Override
            public void performService() {
                if (service) {
                    throw new IllegalArgumentException("Auto zostało już serwisowane");
                }

                service = true;
            }

            @Override
            public boolean isServiced() {
                return service;
            }
        };

        System.out.println(Vehicle.getTotalVehicles());
        servicable.performService();
        System.out.println("Czy stacja po przeglądzie: " + servicable.isServiced());
    }
}
