package wardrobe_recs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Loads weather data from a file and stores the readings for each date.
 * 
 * @author Maddie
 */
public class WeatherLoader{

    private final HashMap<LocalDate, WeatherData> readings;

    public WeatherLoader(String filePath) {
        this.readings = loadFromFile(filePath);
    }

    /**
     * Reads and parses weather data from the specified file.
     * 
     * @param filePath
     * @return a HashMap mapping each valid LocalDate to it
     */
    public HashMap<LocalDate, WeatherData> loadFromFile(String filePath) {

        HashMap<LocalDate, WeatherData> readings = new HashMap<>();
        List<LocalDate> unavailableDates = new ArrayList<>();

        Path path = Path.of(filePath).toAbsolutePath().normalize();

        if (!Files.exists(path)) {
            System.out.println("Weather file does not exist: " + path);
            return readings;
        }

        List<String> lines;

        try {
            lines = Files.readAllLines(path);
        }
        catch (IOException e) {
            System.out.println("Could not read weather file: " + e.getMessage());
            return readings;
        }

        // parse the rows and skip the header :)
        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            if (line.isBlank()) {
                continue;
            }

            String[] p = line.trim().split("\\s+");

            try {

                if (p.length < 7) {
                    unavailableDates.add(LocalDate.parse(p[0]));
                    continue;
                }

                // check the unavailable weather stuff
                boolean hasNA = false;

                for (int j = 1; j < 7; j++) {
                    if (p[j].equalsIgnoreCase("NA")) {
                        hasNA = true;
                        break;
                    }
                }

                if (hasNA) {
                    unavailableDates.add(LocalDate.parse(p[0]));
                    continue;
                }

                WeatherData weather = new WeatherData(
                    LocalDate.parse(p[0]),
                    Double.parseDouble(p[1]),
                    Double.parseDouble(p[2]),
                    Double.parseDouble(p[3]),
                    Double.parseDouble(p[4]),
                    Double.parseDouble(p[5]),
                    Double.parseDouble(p[6])
                );

                readings.put(weather.getDate(), weather);

            }
            catch (NumberFormatException | NullPointerException e) {
                // skip rows with bad numerical values
                try {
                    unavailableDates.add(LocalDate.parse(p[0]));
                }
                catch (Exception ignored) {
                    // ignore rows with invalid dates
                }
            }
        }

        if (unavailableDates.isEmpty()) {
            System.out.println("All weather dates have complete data!");
        }
        else {
            System.out.println("Unfortunately, the following dates contain incomplete data\nand are not available for recommendations:");

            for (LocalDate date : unavailableDates) {
                System.out.println("  - " + date);
            }
        }

        return readings;
    }


    /**
     * Retrieves the weather data associated with a specified date.
     * 
     * @param date for which the weather data is requested. 
     * @return WeatherData object for the given data
     */
    public WeatherData getData(LocalDate date){

        return readings.get(date);

    }

   
}


