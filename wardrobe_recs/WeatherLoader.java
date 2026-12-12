package wardrobe_recs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
//import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
//import java.util.zip.DataFormatException;

public class WeatherLoader{

    private final List<WeatherData> readings;

    public WeatherLoader(String filePath) {
        this.readings = loadFromFile(filePath);
    }

    /**
     * 
     * @param filePath
     * @return WeatherData parsed into a List of WeatherData objects
     */
    public List<WeatherData> loadFromFile(String filePath) {

        List<WeatherData> readings = new ArrayList<>();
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

                readings.add(weather);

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
            System.out.println("The following dates contain incomplete data:\n");

            for (LocalDate date : unavailableDates) {
                System.out.println("  - " + date);
            }
        }

        return readings;
    }


    /**
     * 
     * @param date
     * @return WeatherData object for the given data
     */
    public WeatherData getData(LocalDate date){

        for (WeatherData w : readings){
            if (w.getDate().equals(date)){
                return w;
            }
        }

        return null;

    }

   
}


