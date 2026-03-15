import java.util.*;
import java.util.stream.Collectors;

/**
 *Championship Statistics utility class, provides static statistical methods
 */
public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) return 0;
        return drivers.stream().mapToInt(Driver::getTotalPoints).average().orElse(0);
    }
/**
 * 
 * @param drivers
 * @return
 */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers.isEmpty()) return "No Data";
        return drivers.stream()
                .collect(Collectors.groupingBy(Driver::getCountry, Collectors.summingInt(Driver::getTotalPoints)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No Data");
    }
/**
 * 
 * @param manager
 * @return
 */
    public static int getTotalRacesHeld(ChampionshipManager manager) {
        return manager.getRaces().size();
    }
}