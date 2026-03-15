/**
 * Carvael Car subclass
 */
public class GravelCar extends RallyCar {
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }
/**
 * 
 * @return
 */
    public double getSuspensionTravel() { return suspensionTravel; }

    @Override
    public double calculatePerformance() {
        return horsepower * 0.85 + suspensionTravel * 2;
    }
}
