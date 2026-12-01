package Sklep;

import java.util.Arrays;

public class ShoppingCart {
    private Product[] products;
    private int count = 0;

    public ShoppingCart(int capacity) {
        if (capacity <= 0){
            throw new IllegalArgumentException("Capacity nie może być mniejsze od jednego");
        }

        this.products = new Product[capacity];
    }

    public void addProduct(Product product){
        if (product == null || count >= products.length){
            throw new IllegalArgumentException("Produkt nie może być pusty albo nie ma już miejsca w koszyku");
        }
        products[count] = product;
        count++;
    }

    public Product[] getItems(){
        return Arrays.copyOf(products, count);
    }

    public double calculateTotal(){
        double sum = 0.0;
        for (Product product : getItems()){
            sum += product.calculateFinalPrice();
        }

        return sum;
    }
}
