package Sklep;

public class Main {
    static void main(String[] args) {
        ShoppingCart wozek = new ShoppingCart(4);

        wozek.addProduct(new PhisicalProduct("SKU-01", "Klawiatura mechaniczna", 300.0, 1.2));
        wozek.addProduct(new PhisicalProduct("SKU-02", "costam mechaniczna", 400.0, 25.0));
        wozek.addProduct(new DigitalProduct("SKU-03", "blabla mechaniczna", 100.0, 300));

        for (Product product : wozek.getItems()){
            System.out.println(product.toString());
            System.out.println("Final price: " + product.calculateFinalPrice(2));
            if (product instanceof Discountable d){
                System.out.println("Standard discount: " + d.applyStandardDiscount());
            }
        }

        System.out.println("Total: " + wozek.calculateTotal());

        Discountable kartaPodarunkowa = new Discountable() {
            @Override
            public double applyDiscount(double percent) {
                if (percent < 0 || percent > 50){
                    throw new IllegalArgumentException("Niepoprawna wartość zniżki");
                }

                return 200.00 * (1 - percent / 100.0);
            }
        };

        System.out.println("Karta podarunkowa discount: " + kartaPodarunkowa.applyDiscount(25.0));

        System.out.println(Product.getCreatedProducts());
    }
}
