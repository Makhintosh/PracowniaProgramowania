package Sklep;

public class DigitalProduct extends Product{
    private int fileSizeMb;

    public DigitalProduct(String sku, String name, double basePrice, int fileSizeMb) {
        super(sku, name, basePrice);

        if (fileSizeMb < 0){
            throw new IllegalArgumentException("fileSize musi być większy niż 0");
        }

        this.fileSizeMb = fileSizeMb;
    }

    @Override
    public double calculateFinalPrice() {
        return basePrice;
    }
}
