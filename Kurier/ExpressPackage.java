package Kurier;

public class ExpressPackage extends Package implements Insuranceable{
    private boolean weekend = false;

    public ExpressPackage(String code, String name, double weight, double baseCost, boolean weekend) {
        super(code, name, weight, baseCost);
        this.weekend = weekend;
    }


    @Override
    public double packagePrice() {
        if (weekend){
            return getBaseCost() + 20.00 + 15.00;
        } else {
            return getBaseCost() + 20.00;
        }
    }

    @Override
    public double insuranceCost() {
        return packagePrice() * 0.1;
    }
}
