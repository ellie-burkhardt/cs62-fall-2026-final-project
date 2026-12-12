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

        // TODO: cite this line of code from GeeksForGeeks
        Path path = Path.of(filePath).toAbsolutePath().normalize();

        if (!Files.exists(path)) {
            System.out.println("Weather file does not exist: " + path);
            return readings;
        }

        // Store all lines
        List<String> lines; 

        try { 
            lines = Files.readAllLines(Path.of(filePath));
        } 
        
        catch (IOException e) {
            System.out.println("Could not read weather file: " + e.getMessage());
            return readings;
        }

        // Now parse by line
        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            // Skip blank lines
            if (line.isBlank()) { 
                continue;
            }

            // split by two or more spaces "\\s+" <-- syntax for spaces
            String[] p = line.trim().split("\\s+");  
            // what to do with the data that doesn't have certain items?

            try {

                // line has all 7 columns?
                if (p.length < 7) {
                    System.out.println("Skipping incomplete weather row: " + line);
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
            // TODO: don't understand this syntax but f it we ball
            catch (NumberFormatException | NullPointerException e) {
                System.out.println("Skipping invalid weather row: " + line);
            }
                  
        }
        
        // CHECK!!!
        System.out.println("Successfully loaded " + readings.size() + " weather readings.");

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


