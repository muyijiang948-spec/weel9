/**
 * Driver class,manages personal info,points and car
 */
public class Driver {
    private String name;
    private String country;
    private int totalPoints;
    private RallyCar car;
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.totalPoints = 0;
        this.car = car;
    }
/**
 * 
 * @return
 */
    public String getName() { return name; }
    public String getCountry() { return country; }
    public int getTotalPoints() { return totalPoints; }
    public RallyCar getCar() { return car; }
    public void setCar(RallyCar car) { this.car = car; }

    public void addPoints(int points) {
        if (points > 0) this.totalPoints += points;
    }
}