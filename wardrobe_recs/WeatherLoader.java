package wardrobe_recs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Loads weather records from disk and indexes complete entries by date
public class WeatherLoader {

    private final HashMap<LocalDate, WeatherData> readings;

    public WeatherLoader(String filePath) {
        this.readings = loadFromFile(filePath);
    }

    /**
     * Parses weather rows from the given file and skips incomplete or invalid lines.
     *
     * @param filePath path to the weather data file
     * @return map of dates to complete WeatherData records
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
        } catch (IOException e) {
            System.out.println("Could not read weather file: " + e.getMessage());
            return readings;
        }

        // Skip header row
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

                // Skip rows containing missing ("NA") values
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

            } catch (NumberFormatException | NullPointerException e) {
                try {
                    unavailableDates.add(LocalDate.parse(p[0]));
                } catch (Exception ignored) {
                    // Skip rows with unparseable dates
                }
            }
        }

        if (unavailableDates.isEmpty()) {
            System.out.println("All weather dates have complete data!");
        } else {
            System.out.println("The following dates contain incomplete data:\n");

            for (LocalDate date : unavailableDates) {
                System.out.println(" - " + date);
            }
        }

        return readings;
    }

    /**
     * Returns weather data for a date, or null if missing/incomplete.
     *
     * @param date target date
     * @return WeatherData for the date, or null
     */
    public WeatherData getData(LocalDate date) {
        return readings.get(date);
    }
}