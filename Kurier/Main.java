package Kurier;

public class Main {
    static void main(String[] args) {
        LogisticallCentrum centrum = new LogisticallCentrum(4);

        centrum.addPackage(new StandardPackage("C1242", "Paczka1", 23.10, 10.00, 7));
        centrum.addPackage(new StandardPackage("B7652", "Paczka2", 9.67, 12.00, 21));
        centrum.addPackage(new ExpressPackage("N2137", "Paczka3", 5.24, 21.32, true));

        for (Package packages : centrum.getPaczki()){
            System.out.println("Paczka: " + packages.toString());
            System.out.println("Koszt końcowy: " + packages.packagePrice());
            if (packages instanceof Insuranceable i){
                System.out.println(i.comment());
                System.out.println("Koszt ubezpieczenia: " + i.insuranceCost());
            }
        }

        System.out.println("Totalny koszt paczek: " + centrum.totalCost());
        System.out.println("Liczba utworzonych paczek: " + Package.getCount());

        Insuranceable insuranceable = new Insuranceable() {
            @Override
            public double insuranceCost() {
                return 0.20;
            }
        };

        System.out.println("Klasa anonimowa: " + insuranceable.insuranceCost());
    }
}
