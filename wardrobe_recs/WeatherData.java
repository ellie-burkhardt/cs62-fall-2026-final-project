package wardrobe_recs;

import java.time.LocalDate;

// Holds daily weather metrics used to score clothing suitability
public class WeatherData {
    private final LocalDate date;
    private final double highF;
    private final double lowF;
    private final double humidityPercent;
    private final double precipitationMm;
    private final double gradientF;
    private final double windMph;

    /**
     * Stores one day's weather data.
     *
     * @param date date of the observation
     * @param highF daily high temperature (°F)
     * @param lowF daily low temperature (°F)
     * @param humidityPercent relative humidity (%)
     * @param precipitationMm precipitation (mm)
     * @param gradientF temperature swing (°F)
     * @param windMph wind speed (mph)
     */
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

    public LocalDate getDate() {
        return date;
    }

    public double getHighF() {
        return highF;
    }

    public double getLowF() {
        return lowF;
    }

    public double getHumidityPercent() {
        return humidityPercent;
    }

    public double getPrecipitationMm() {
        return precipitationMm;
    }

    public double getGradientF() {
        return gradientF;
    }

    public double getWindMph() {
        return windMph;
    }

    public double getAverageF() {
        return (highF + lowF) / 2.0;
    }

    // Threshold for rain: at least 1.0 mm
    public boolean isRainy() {
        return precipitationMm >= 1.0;
    }

    // Threshold for wind: at least 15 mph
    public boolean isWindy() {
        return windMph >= 15;
    }

    @Override
    public String toString() {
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