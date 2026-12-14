package wardrobe_recs;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents weather data for a specific date.
 * 
 * @author Maddie
 */
public class WeatherData implements Serializable {
    private final LocalDate date;
    private final double highF;
    private final double lowF;
    private final double humidityPercent;
    private final double precipitationMm;
    private final double gradientF;
    private final double windMph;


    // Constructor 
    public WeatherData(LocalDate date, double highF, double lowF, double humidityPercent,
        double precipitationMm, double gradientF, double windMph) {
            this.date = date;
            this.highF = highF;
            this.lowF = lowF;
            this.humidityPercent = humidityPercent;
            this.precipitationMm = precipitationMm;
            this.gradientF = gradientF;
            this.windMph = windMph;
        }

    // Getter functions for each:

    /** 
     * @return the recorded date 
     * */
    public LocalDate getDate() { 
        return date; 
    }

    /** 
     * @return the high temperature in Fahrenheit 
     * */
    public double getHighF() { 
        return highF; 
    }

    /** 
     * @return the low temperature in Fahrenheit 
     * */
    public double getLowF() {
        return lowF; 
    }

    /** 
     * @return the humidity percentage 
     * */
    public double getHumidityPercent() {
        return humidityPercent; 
    }

    /** 
     * @return the precipitation in millimeters 
     * */
    public double getPrecipitationMm() { 
        return precipitationMm; 
    }

    /** 
     * @return the temperature gradient in Fahrenheit 
     * */
    public double getGradientF() { 
        return gradientF; 
    }

    /** 
     * @return the wind speed in miles per hour 
     * */
    public double getWindMph() { 
        return windMph; 
    }

    /** 
     * @return the average temperature in Fahrenheit 
     * */
    public double getAverageF() { 
        return (highF + lowF) / 2.0; 
    }

    /** 
     * @return true if precipitation is at least 1 mm 
     * */
    public boolean isRainy() {
        return precipitationMm >= 1.0; 
    }

    /** 
     * @return true if wind speed is at least 15 mph 
     * */
    public boolean isWindy() {
        return windMph >= 15; 
    }

    @Override 
    public String toString(){
        return "WeatherData{" +
        "date =" + date +
        ", highF: " + highF +
        ", lowF: " + lowF +
        ", humidityPercent: " + humidityPercent +
        ", precipitationMm: " + precipitationMm +
        ", gradientF: " + gradientF +
        ", windMph: " + windMph +
        '}';
    }

}