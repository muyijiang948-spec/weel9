import java.util.List;

/**
 *Main calss
 */
public class Main {
    //1. Initialize singleton manager<
        public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();
//2. Create cars and register drivers
        RallyCar gravelCar = new GravelCar("Toyota", "Yaris WRC", 380, 25.0);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20 WRC", 390, 1200.0);

        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", asphaltCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);
//3. Simulate two races on different surfaces
        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyväskylä");
        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);
        manager.addRaceResult(rallyFinland);

        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);
// 4. Demonstrate car switching
        System.out.println("=== Demonstrating Car Switching ===");
        System.out.println("Before switch: " + ogier.getName() + " drives " + ogier.getCar().getModel());
        ogier.setCar(asphaltCar);
        System.out.println("After switch: " + ogier.getName() + " drives " + ogier.getCar().getModel() + "\n");
//5. Display championship standings
        System.out.println("=== CHAMPIONSHIP STANDINGS ===");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings(manager);
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.printf("%d. %s (%s): %d points%n", i+1, d.getName(), d.getCountry(), d.getTotalPoints());
        }
 //  6. Display leading driver
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver(manager);
        System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
//7. Display statistics
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipManager.getTotalRaces());
        System.out.printf("Average Points Per Driver: %.2f%n", ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints(manager));
//8. Display detailed race results
        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");
            List<Driver> results = race.getResults();
            for (int i = 0; i < results.size(); i++) {
                Driver d = results.get(i);
                System.out.printf("  Position %d: %s - %d points%n", i+1, d.getName(), race.getDriverPoints(d));
            }
        }
/// 9. Display performance ratings for different car types
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f%n", gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltCar.calculatePerformance());
    }
}