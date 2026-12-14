/**
 * Recommends a complete outfit based on the weather forecast, user's preferred
 * vibe, and planned activity level. It evaluates clothing in each category, and 
 * each piece of clothing receives a suitability score based on its weight, 
 * activity level, vibe, fabric, and the day's weather conditions. The highest-scoring 
 * item in each category is selected to create an outfit.
 * 
 * Note that the values for the tempurature range were made using generative AI.
 * ChatGPT was prompted to give a table of appropriate temperature ranges for each
 * clothing type. Then, I wrote SO MANY if-else statements. I am now at the point
 * where I never want to see an if-else statement ever again in my life.
 *
 * -- Ellie
 * 
 * @author Ellie
 */

package wardrobe_recs;

import java.time.LocalDate;
import java.util.ArrayList;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;
import clothing.general.ActivityLevel;

// Scores wardrobe candidates by temperature, rain, fabric, vibe, and activity level
public class Recommender {

    private ArrayList<Clothing> outerlist;
    private ArrayList<Clothing> pantslist;
    private ArrayList<Clothing> shirtlist;
    private ArrayList<Clothing> shoeslist;
    private ArrayList<Clothing> sockslist;

    /**
     * Creates a complete outfit recommendation for a specified date.
     * 
     * @param date
     * @param wl
     * @param v
     * @param a
     * @param w
     * @return
     */
    public Outfit makeRecommendation(LocalDate date, WeatherLoader wl, Vibe v, ActivityLevel a, Wardrobe w) {

        WeatherData wd = wl.getData(date);

        if (wd == null) {
            return null;
        }

        // Split the wardrobe into separate lists by clothing category
        outerlist = w.getClothing("Outerwear");
        pantslist = w.getClothing("Pants");
        shirtlist = w.getClothing("Shirt");
        shoeslist = w.getClothing("Shoe");
        sockslist = w.getClothing("Sock");

        Outerwear outerwear = findBestMatch(
                outerlist, Outerwear.class, wd, v, null, a
        );

        Pants pants = findBestMatch(
                pantslist, Pants.class, wd, v, null, a
        );

        Shirt shirt = findBestMatch(
                shirtlist, Shirt.class, wd, v, null, a
        );

        Shoes shoes = findBestMatch(
                shoeslist, Shoes.class, wd, v, null, a
        );

        Socks socks = findBestMatch(
                sockslist, Socks.class, wd, v, null, a
        );

        // Require a match in every category to form a complete outfit
        if (outerwear == null || pants == null || shirt == null ||
                shoes == null || socks == null) {
            return null;
        }

        // Save the weather, vibe, and activity level inside the outfit so the user sees why it was picked
        Outfit returnedOutfit = new Outfit(outerwear, pants, shirt, shoes, socks, wd, a);

        return returnedOutfit;
    }

    /**
     * Selects the highest-scoring item of a given Clothing subclass.
     *
     * @param clothingList items to evaluate
     * @param clothingType target category class
     * @param weather day's weather data
     * @param vibe preferred vibe
     * @param color optional color filter
     * @param level expected activity level
     * @return best-matching item, or null if none match
     */
    public static <generalObj extends Clothing> generalObj findBestMatch(
            ArrayList<Clothing> clothingList,
            Class<generalObj> clothingType,
            WeatherData weather,
            Vibe vibe,
            Color color,
            ActivityLevel level
    ) {

        generalObj bestMatch = null;
        int highestScore = Integer.MIN_VALUE;

        for (Clothing clothing : clothingList) {

            // Skip anything that isn't the requested clothing type
            if (!clothingType.isInstance(clothing)) {
                continue;
            }

            generalObj item = clothingType.cast(clothing);

            int score = calculateScore(item, weather, vibe, color, level);

            if (score > highestScore) {
                highestScore = score;
                bestMatch = item;
            }
        }

        return bestMatch;
    }

    /**
     * Computes a total suitability score from weight, activity, vibe, and weather.
     *
     * @param item item being scored
     * @param weather day's weather data
     * @param vibe preferred vibe
     * @param color optional color preference
     * @param level expected activity level
     * @return combined compatibility score
     */
    public static int calculateScore(Clothing item, WeatherData weather, Vibe vibe, Color color, ActivityLevel level) {

        int score = 0;

        double high = weather.getHighF();

        // Score garment weight against the day's high temperature
        switch (item.getWeight()) {

            case LIGHTWEIGHT -> {
                if (high >= 75) { score += 3; }
                else if (high >= 60) { score += 2; }
                else if (high >= 50) { score += 1; }
                else { score -= 2; }
            }

            case MIDWEIGHT -> {
                if (high >= 55 && high <= 75) { score += 3; }
                else if (high >= 45 && high < 55) { score += 2; }
                else if (high > 75 && high <= 85) { score += 2; }
                else { score -= 1; }
            }

            case HEAVYWEIGHT -> {
                if (high < 45) { score += 3; }
                else if (high < 55) { score += 2; }
                else if (high < 65) { score += 1; }
                else { score -= 2; }
            }
        }

        // Reward items matching the user's planned activity level and vibe
        if (item.getActivityLevel() == level) { score += 2; }

        if (item.getVibe() == vibe) { score += 2; }

        // Add category- and fabric-specific weather suitability points
        score += calculateWeatherScore(item, weather);

        return score;
    }

    /**
     * Dispatches weather scoring to the appropriate category-specific method.
     *
     * @param item item to evaluate
     * @param weather day's weather data
     * @return weather suitability score
     */
    public static int calculateWeatherScore(Clothing item, WeatherData weather) {

        if (item instanceof Pants) {
            return calculatePantsWeatherScore((Pants) item, weather);
        }

        if (item instanceof Shirt) {
            return calculateShirtWeatherScore((Shirt) item, weather);
        }

        if (item instanceof Outerwear) {
            return calculateOuterwearWeatherScore((Outerwear) item, weather);
        }

        if (item instanceof Shoes) {
            return calculateShoeWeatherScore((Shoes) item, weather);
        }

        if (item instanceof Socks) {
            return calculateSocksWeatherScore((Socks) item, weather);
        }

        return 0;
    }

    /**
     * Scores how well a fabric handles the day's temperature and rain
     * 
     * @param fabric the fabric of the clothing item
     * @param weather the weatherData for the given date
     * @return score of fabric based on weather
     */
    public static int calculateFabricWeatherScore(Fabric fabric, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double rain = weather.getPrecipitationMm();

        switch (fabric) {

            case COTTON -> {
                if (high >= 65 && high <= 80) score += 3;
                else if (high > 80) score -= 2;

                if (rain >= 0.5) score -= 2;
            }

            case DENIM -> {
                if (high >= 50 && high <= 70) score += 3;
                else if (high > 80) score -= 2;

                if (rain >= 0.5) score -= 2;
            }

            case LINEN -> {
                if (high >= 80) score += 4;
                else if (high >= 70) score += 2;
                else if (high < 60) score -= 3;

                if (rain >= 0.5) score -= 2;
            }

            case POLYESTER -> {
                if (high >= 65 && high <= 85) score += 2;

                // Polyester dries quickly in wet weather
                if (rain >= 0.5) score += 1;
            }

            case WOOL -> {
                if (high < 50) score += 4;
                else if (high < 65) score += 2;
                else if (high > 80) score -= 3;
            }

            case LEATHER -> {
                if (high >= 50 && high <= 70) score += 2;
                else if (high > 80) score -= 3;

                // Penalize leather in the rain so it doesn't get damaged
                if (rain >= 0.5) score -= 3;
            }
        }

        return score;
    }

    /**
     * Calculates the weather suitability score for a piece of outerwear
     * 
     * @param outerwear
     * @param weather
     * @return the combined outerwear type and fabric weather suitability score
     */
    public static int calculateOuterwearWeatherScore(Outerwear outerwear, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();

        switch (outerwear.getOuterwearType()) {

            case JACKET -> {
                if (high < 50) { score += 4; }
                else if (high < 65) { score += 3; }
                else if (high < 75) { score += 1; }
                else { score -= 3; }

                if (low < 40) { score += 1; }
            }

            case COAT -> {
                if (high < 40) { score += 4; }
                else if (high < 55) { score += 3; }
                else if (high < 65) { score += 1; }
                else { score -= 3; }

                if (low < 35) { score += 1; }
            }

            case RAINCOAT -> {
                if (rain >= 5) { score += 4; }
                else if (rain >= 2) { score += 3; }
                else if (rain >= 0.5) { score += 2; }
                else { score -= 2; }

                if (high > 80) { score -= 2; }
            }

            case WINDBREAKER -> {
                if (high >= 50 && high <= 70) { score += 4; }
                else if (high >= 40 && high < 50) { score += 2; }
                else if (high > 70 && high <= 80) { score += 1; }
                else if (high > 80) { score -= 3; }

                if (low < 45) { score += 1; }
            }

            case SWEATER -> {
                if (high < 50) { score += 4; }
                else if (high < 60) { score += 3; }
                else if (high < 70) { score += 2; }
                else if (high < 80) { score -= 1; }
                else { score -= 3; }
            }

            case VEST -> {
                if (high >= 45 && high <= 60) { score += 4; }
                else if (high > 60 && high <= 70) { score += 2; }
                else if (high >= 35 && high < 45) { score += 2; }
                else if (high > 70) { score -= 2; }
                else { score -= 1; }
            }
        }

        score += calculateFabricWeatherScore(outerwear.getFabric(), weather);

        return score;
    }

     /**
     * Calculates the weather suitability score for a pair of pants
     * 
     * @param pants
     * @param weather
     * @return the combined pants type and fabric weather suitability score
     */
    public static int calculatePantsWeatherScore(Pants pants, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();

        switch (pants.getPantsType()) {

            case SHORTS -> {
                if (high >= 80) { score += 4; }
                else if (high >= 70) { score += 2; }
                else if (high >= 60) { score -= 1; }
                else if (high < 60) { score -= 3; }

                // Factor in cold lows and heavy rain
                if (low < 45) { score -= 3; }
                if (rain >= 5) { score -= 2; }
            }

            case SWEATPANTS -> {
                if (high < 55) { score += 4; }
                else if (high < 65) { score += 3; }
                else if (high < 75) { score += 1; }
                else { score -= 3; }
            }

            case JEANS -> {
                if (high >= 60 && high <= 75) { score += 4; }
                else if (high < 60) { score += 2; }
                else { score -= 2; }
            }

            case DRESS_PANTS -> {
                if (high >= 60 && high <= 75) { score += 4; }
                else if (high >= 50 && high < 60) { score += 2; }
                else if (high > 75) { score -= 2; }
            }

            case KHAKIS -> {
                if (high >= 60 && high <= 75) { score += 4; }
                else if (high >= 50 && high < 60) { score += 2; }
                else if (high > 75) { score -= 2; }
            }

            case LEGGINGS -> {
                if (high >= 55 && high <= 70) { score += 4; }
                else if (high < 55) { score += 2; }
                else if (high > 70) { score -= 2; }
            }

            case SKIRTS -> {
                if (high >= 80) { score += 4; }
                else if (high >= 70) { score += 2; }
                else if (high >= 60) { score -= 1; }
                else if (high < 60) { score -= 3; }

                if (low < 45) { score -= 3; }
                if (rain >= 5) { score -= 2; }
            }
        }

        score += calculateFabricWeatherScore(pants.getFabric(), weather);

        return score;
    }

     /**
     * Calculates the weather suitability score for a shirt
     * 
     * @param shirt
     * @param weather
     * @return the combined shirt type and fabric weather suitability score
     */
    public static int calculateShirtWeatherScore(Shirt shirt, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();

        switch (shirt.getShirtType()) {

            case TSHIRT -> {
                if (high >= 70 && high <= 85) { score += 4; }
                else if (high >= 60 && high < 70) { score += 2; }
                else if (high > 85) { score += 1; }
                else { score -= 3; }

                if (low < 45) { score -= 2; }
            }

            case POLO -> {
                if (high >= 65 && high <= 80) { score += 4; }
                else if (high >= 55 && high < 65) { score += 2; }
                else if (high > 80 && high <= 90) { score += 1; }
                else if (high > 90) { score -= 2; }
                else { score -= 3; }
            }

            case BUTTON_UP -> {
                if (high >= 60 && high <= 75) { score += 4; }
                else if (high >= 50 && high < 60) { score += 2; }
                else if (high > 75 && high <= 85) { score += 1; }
                else if (high > 85) { score -= 2; }
                else { score -= 2; }
            }

            case TANK_TOP -> {
                if (high >= 85) { score += 4; }
                else if (high >= 75) { score += 3; }
                else if (high >= 65) { score += 1; }
                else { score -= 4; }

                if (low < 55) { score -= 2; }
            }

            case SWEATER -> {
                if (high < 45) { score += 4; }
                else if (high < 55) { score += 3; }
                else if (high < 65) { score += 2; }
                else if (high < 75) { score -= 1; }
                else { score -= 3; }
            }

            case HOODIE -> {
                if (high < 50) { score += 4; }
                else if (high < 60) { score += 3; }
                else if (high < 70) { score += 2; }
                else if (high < 80) { score -= 1; }
                else { score -= 3; }

                if (low < 40) { score += 1; }
            }
        }

        score += calculateFabricWeatherScore(shirt.getFabric(), weather);

        return score;
    }

     /**
     * Calculates the weather suitability score for a pair of shoes
     * 
     * @param outerwear
     * @param weather
     * @return the combined shoes type and fabric weather suitability score
     */
    public static int calculateShoeWeatherScore(Shoes shoes, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();

        switch (shoes.getShoeType()) {

            case SNEAKERS -> {
                if (high >= 55 && high <= 80) { score += 4; }
                else if (high >= 40 && high < 55) { score += 2; }
                else if (high > 80 && high <= 90) { score += 2; }
                else if (high > 90) { score -= 1; }
                else { score -= 2; }

                if (rain >= 5) { score -= 2; }
            }

            case BOOTS -> {
                if (high < 45) { score += 4; }
                else if (high < 60) { score += 3; }
                else if (high < 70) { score += 1; }
                else { score -= 2; }

                if (rain >= 5) { score += 1; }
            }

            case SANDALS -> {
                if (high >= 80) { score += 4; }
                else if (high >= 70) { score += 3; }
                else if (high >= 60) { score += 1; }
                else { score -= 4; }

                if (rain >= 5) { score -= 2; }
                if (low < 50) { score -= 2; }
            }

            case DRESS_SHOES -> {
                if (high >= 55 && high <= 75) { score += 4; }
                else if (high >= 45 && high < 55) { score += 2; }
                else if (high > 75 && high <= 85) { score += 1; }
                else if (high > 85) { score -= 2; }
                else { score -= 2; }

                if (rain >= 5) { score -= 2; }
            }

            case RUNNING_SHOES -> {
                if (high >= 50 && high <= 75) { score += 4; }
                else if (high >= 40 && high < 50) { score += 2; }
                else if (high > 75 && high <= 90) { score += 2; }
                else if (high > 90) { score -= 1; }
                else { score -= 2; }

                if (rain >= 5) { score -= 2; }
            }

            case LOAFERS -> {
                if (high >= 60 && high <= 80) { score += 4; }
                else if (high >= 50 && high < 60) { score += 2; }
                else if (high > 80 && high <= 90) { score += 1; }
                else if (high > 90) { score -= 2; }
                else { score -= 2; }

                if (rain >= 5) { score -= 2; }
            }
        }

        score += calculateFabricWeatherScore(shoes.getFabric(), weather);

        return score;
    }

     /**
     * Calculates the weather suitability score for a pair of socks
     * 
     * @param socks
     * @param weather
     * @returnthe combined socks type and fabric weather suitability score
     */
    public static int calculateSocksWeatherScore(Socks socks, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();

        switch (socks.getSocksType()) {

            case ANKLE -> {
                if (high >= 65 && high <= 85) { score += 4; }
                else if (high >= 55 && high < 65) { score += 2; }
                else if (high > 85) { score += 1; }
                else { score -= 2; }

                if (low < 45) { score -= 2; }
            }

            case CREW -> {
                if (high >= 45 && high <= 70) { score += 4; }
                else if (high > 70 && high <= 80) { score += 2; }
                else if (high > 80) { score -= 2; }
                else { score += 1; }

                if (low < 40) { score += 1; }
            }

            case KNEE_HIGH -> {
                if (high < 55) { score += 4; }
                else if (high < 65) { score += 3; }
                else if (high < 75) { score += 1; }
                else { score -= 3; }
            }

            case NO_SHOW -> {
                if (high >= 70 && high <= 90) { score += 4; }
                else if (high >= 60 && high < 70) { score += 2; }
                else if (high > 90) { score += 1; }
                else { score -= 3; }

                if (low < 50) { score -= 2; }
            }

            case COMPRESSION -> {
                if (high >= 50 && high <= 80) { score += 3; }
                else if (high >= 40 && high < 50) { score += 2; }
                else if (high > 80 && high <= 90) { score += 1; }
                else if (high > 90) { score -= 2; }
                else { score -= 1; }
            }
        }

        return score;
    }
}