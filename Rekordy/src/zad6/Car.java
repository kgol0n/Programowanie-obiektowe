package zad6;

public record Car(String brand, String model, double fuelConsumptionPer100km) {
    double fuelCost(double fuelPrice, double distance){
        return ((this.fuelConsumptionPer100km*distance)/100 * fuelPrice);
    }
}
