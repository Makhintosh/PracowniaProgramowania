package Kurier;

import java.util.Arrays;

public class LogisticallCentrum {
    private Package[] paczki;
    private int count = 0;

    public LogisticallCentrum(int capacity) {
        if (capacity <= 0){
            throw new IllegalArgumentException("Pojemność nie może być mniejsz niż 1");
        }

        this.paczki = new Package[capacity];
    }

    public void addPackage(Package paczka){
        if (paczka == null || count >= paczki.length){
            throw new IllegalArgumentException("Paczka nie może być pusta albo zabrakło już miejsca");
        }

        paczki[count] = paczka;
        count++;
    }

    public Package[] getPaczki() {
        return Arrays.copyOf(paczki, count);
    }

    public double totalCost(){
        double sum = 0.0;
        for (Package packages : getPaczki()){
            sum += packages.packagePrice();
            if (packages instanceof Insuranceable i){
                sum += i.insuranceCost();
            }
        }
        return sum;
    }
}
