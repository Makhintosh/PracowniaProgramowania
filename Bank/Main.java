package Bank;

public class Main {
    public static void main(String[] args) {
        SavingsAccount acc = new SavingsAccount("Anna", 1000.0, 0.05);
        acc.addInterest();
        acc.printBalance();
    }
}
