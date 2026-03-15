import java.util.*;

/**
 *ChampionshipManager --globally unique for managing all drivers and races
 */
public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    private ChampionshipManager() {}

    public static synchronized ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    public static List<Driver> getChampionshipStandings(ChampionshipManager manager) {
        List<Driver> sortedDrivers = new ArrayList<>(manager.drivers);
        sortedDrivers.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return sortedDrivers;
    }

    public static Driver getLeadingDriver(ChampionshipManager manager) {
        return getChampionshipStandings(manager).get(0);
    }

    public static int getTotalChampionshipPoints(ChampionshipManager manager) {
        return manager.drivers.stream().mapToInt(Driver::getTotalPoints).sum();
    }
/**
 * 
 * @return
 */
    public List<Driver> getDrivers() { return drivers; }
    public List<RallyRaceResult> getRaces() { return races; }
    public static int getTotalDrivers() { return totalDrivers; }
    public static int getTotalRaces() { return totalRaces; }
}