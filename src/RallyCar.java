/**
 *  abstrct Rally car class,define basic properties and perdormance calculation method
 */
public abstract class RallyCar {
    protected String make;
    protected String model;
    protected int horsepower;
    /**
     * 
     * @param make
     * @param model
     * @param horsepower
     */

    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getHorsepower() { return horsepower; }
    /**
     * 
     * @return
     */

    public abstract double calculatePerformance();
}