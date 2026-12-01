package Kurier;

public interface Insuranceable {
    double insuranceCost();
    default String comment(){
        return "Przesyłka objęta ubezbieczeniem";
    }
}
