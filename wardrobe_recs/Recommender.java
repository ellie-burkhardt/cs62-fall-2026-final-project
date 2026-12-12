/**
 * Note that the values for the tempurature range were made using generative AI. 
 * ChatGPT was prompted to give a table of appropriate tempurature ranges for each 
 * clothing type. Then, I wrote SO MANY if-else statements. I am now at the point
 * where I never want to se an if-else statement ever again in my life. 
 * 
 * -- Ellie
 * 
 * // TODO: Check for errors and add coments 
 * 
 */

package wardrobe_recs;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import clothing.general.Clothing;
//import clothing.general.ClothingType;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
//import clothing.general.Weight;
import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;


public class Recommender {

    private ArrayList<Clothing> outerlist;
    private ArrayList<Clothing> pantslist;
    private ArrayList<Clothing> shirtlist;
    private ArrayList<Clothing> shoeslist;
    private ArrayList<Clothing> sockslist;

    public Outfit makeRecommendation(LocalDate date, WeatherLoader wl, Vibe v, Wardrobe w){

        List<WeatherData> Weather_Data = wl.loadFromFile("data/processed/claremont_weather_data.txt");

        WeatherData wd = wl.getData(date);

        // store each type of clothes in their own list
        outerlist = w.getClothing("outerwear");
        pantslist = w.getClothing("pants");
        shirtlist = w.getClothing("shirt");
        shoeslist = w.getClothing("shoes");
        sockslist = w.getClothing("socks");

        ArrayList<ArrayList<Clothing>> bigList = new ArrayList<>(List.of(outerlist, pantslist, shirtlist, shoeslist, sockslist));

        Outerwear outerwear = findBestMatch(outerlist, Outerwear.class, wd, v, null);

        Pants pants = findBestMatch(pantslist, Pants.class, wd, v, null);

        Shirt shirt = findBestMatch(shirtlist, Shirt.class, wd, v, null);

        Shoes shoes = findBestMatch(shoeslist, Shoes.class, wd, v, null);

        Socks socks = findBestMatch(sockslist, Socks.class, wd, v, null);

        // TODO: write code so this doesn't happen
        // Make sure every clothing category has an available match
        if (outerwear == null || pants == null || shirt == null ||
            shoes == null || socks == null) {
            return null;
        }

        // Create and return the outfit
        Outfit returnedOutfit = new Outfit(outerwear, pants, shirt, shoes, socks);

        return returnedOutfit;

    }

    /**
     * Using a score system (oooh fancy) to select the best general clothing object
     * 
     * @param <generalObj>
     * @param clothingList
     * @param clothingType
     * @param fabric
     * @param weight
     * @param vibe
     * @param color
     * @return
     */
    public static <generalObj extends Clothing> generalObj findBestMatch(ArrayList<Clothing> clothingList, Class<generalObj> clothingType, WeatherData weather, Vibe vibe, Color color){
        
        // Initialize generalObj
        generalObj bestMatch = null; 
        int highestScore = -1; 

        // delete
        System.out.println(clothingList.toString());

        for (Clothing clothing : clothingList) {

             // Only consider the actual clothing category
            if (!clothingType.isInstance(clothing)) {
                continue;
            }

            generalObj item = clothingType.cast(clothing);

            int score = calculateScore(
                item, weather, vibe, color
            );

            // delete
            
            System.out.println("score: " + score);

            if (score > highestScore) {
                highestScore = score;
                bestMatch = item;
            }
        }

        // delete
        System.out.println("high: " + highestScore);

        return bestMatch;

    }

    /**
     * The actual method to do the fancy calculation of scores
     * 
     * @param item
     * @param fabric
     * @param weight
     * @param vibe
     * @param color
     * @return
     */
    public static int calculateScore(Clothing item, WeatherData weather, Vibe vibe, Color color) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();

        // Score clothing weight based on temperature
        switch (item.getWeight()) {

            case LIGHTWEIGHT -> {
                if (high >= 75) {score += 3;}
                else if (high >= 60) {score += 2;}
                else if (high >= 50) {score += 1;}
                else {score -= 2;}
            }

            case MIDWEIGHT -> {
                if (high >= 55 && high <= 75) {score += 3;}
                else if (high >= 45 && high < 55) {score += 2;}
                else if (high > 75 && high <= 85) {score += 2;}
                else {score -= 1;}
            }

            case HEAVYWEIGHT -> {
                if (high < 45) {score += 3;}
                else if (high < 55) {score += 2;}
                else if (high < 65) {score += 1;}
                else {score -= 2;}
            }
        }

        // Score vibe
        if (item.getVibe() == vibe) {score += 2;}

        // Score color
        if (item.getColor() == color) {score += 1;}

        // Add specific weather suitability score
        score += calculateWeatherScore(item, weather);

        return score;
    }

    // Weather scores

    /**
     * General method to calculate the weather score for any object 
     * 
     * @param item
     * @param weather
     * @return
     */
    public static int calculateWeatherScore(Clothing item, WeatherData weather) {

        // documentation for instanceof: https://www.geeksforgeeks.org/java/instanceof-keyword-in-java/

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

    public static int calculateFabricWeatherScore(Fabric fabric, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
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

                // remember that polyester dries quickly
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

                // leader gets ruined in wet weather
                if (rain >= 0.5) score -= 3;
            }
        }

        return score;
    }

    public static int calculateOuterwearWeatherScore(Outerwear outerwear, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();
        double gradient = weather.getGradientF();

        switch (outerwear.getOuterwearType()) {

            case JACKET -> {
                if (high < 50) {score += 4;}
                else if (high < 65) {score += 3;}
                else if (high < 75) {score += 1;}
                else {score -= 3;}

                if (low < 40) {score += 1;}
            }

            case COAT -> {
                if (high < 40) {score += 4;}
                else if (high < 55) {score += 3;}
                else if (high < 65) {score += 1;}
                else {score -= 3;}

                if (low < 35) {score += 1;}
            }

            case RAINCOAT -> {
                if (rain >= 5) {score += 4;}
                else if (rain >= 2) {score += 3;}
                else if (rain >= 0.5) {score += 2;}
                else {score -= 2;}

                if (high > 80) {score -= 2;}
            }

            case WINDBREAKER -> {
                if (high >= 50 && high <= 70) {score += 4;}
                else if (high >= 40 && high < 50) {score += 2;}
                else if (high > 70 && high <= 80) {score += 1;}
                else if (high > 80) {score -= 3;}

                if (low < 45) {score += 1;}
            }

            case SWEATER -> {
                if (high < 50) {score += 4;}
                else if (high < 60) {score += 3;}
                else if (high < 70) {score += 2;}
                else if (high < 80) {score -= 1;}
                else {score -= 3;}
            }

            case VEST -> {
                if (high >= 45 && high <= 60) {score += 4;}
                else if (high > 60 && high <= 70) {score += 2;}
                else if (high >= 35 && high < 45) {score += 2;}
                else if (high > 70) {score -= 2;}
                else {score -= 1;}
            }
        }

        score += calculateFabricWeatherScore(outerwear.getFabric(), weather);

        return score;
    }

    public static int calculatePantsWeatherScore(Pants pants, WeatherData weather){

        int score = 0; 

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();
        double gradient = weather.getGradientF();

        switch (pants.getPantsType()){
            
            case SHORTS -> {
                // calculate for high 
                if (high >= 80) {score += 4;}
                else if (high >= 70) {score += 2;}
                else if (high >= 60) {score -= 1;}
                else if (high < 60) {score -= 3;}

                // also look at low bc shorts are bad in cold
                if (low < 45) {score -= 3;}
            }

            case SWEATPANTS -> {
                // calculate for high
                if (high < 55) {score += 4;}
                else if (high < 65) {score += 3;}
                else if (high < 75) {score += 1;}
                else {score -= 3;}

                // we don't look at low bc sweatpants are good in cold
            }

            case JEANS -> {
                // calculate for high only
                if (high >= 60 && high <= 75) {score += 4;}
                else if (high < 60) {score += 2;}
                else {score -= 2;}
            }

            case DRESS_PANTS -> {
                if (high >= 60 && high <= 75) {score += 4;}
                else if (high >= 50 && high < 60) {score += 2;}
                else if (high > 75) {score -= 2;}
            }

            case KHAKIS -> {
                if (high >= 60 && high <= 75) {score += 4;}
                else if (high >= 50 && high < 60) {score += 2;}
                else if (high > 75) {score -= 2;}
            }

            case LEGGINGS -> {
                // leggins go a little colder than pants
                if (high >= 55 && high <= 70) {score += 4;}
                else if (high < 55) {score += 2;}
                else if (high > 70) {score -= 2;}
            }

            case SKIRTS -> {
                // same scoring as shorts
                if (high >= 80) {score += 4;}
                else if (high >= 70) {score += 2;}
                else if (high >= 60) {score -= 1;}
                else if (high < 60) {score -= 3;}

                if (low < 45) {score -= 3;}
            }

        }

        // Add fabric weather score
        score += calculateFabricWeatherScore(pants.getFabric(), weather);

        return score;
    }

    public static int calculateShirtWeatherScore(Shirt shirt, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();
        double gradient = weather.getGradientF();

        switch (shirt.getShirtType()) {

            case TSHIRT -> {
                if (high >= 70 && high <= 85) {score += 4;}
                else if (high >= 60 && high < 70) {score += 2;}
                else if (high > 85) {score += 1;}
                else {score -= 3;}

                if (low < 45) {score -= 2;}
            }

            case POLO -> {
                if (high >= 65 && high <= 80) {score += 4;}
                else if (high >= 55 && high < 65) {score += 2;}
                else if (high > 80 && high <= 90) {score += 1;}
                else if (high > 90) {score -= 2;}
                else {score -= 3;}
            }

            case BUTTON_UP -> {
                if (high >= 60 && high <= 75) {score += 4;}
                else if (high >= 50 && high < 60) {score += 2;}
                else if (high > 75 && high <= 85) {score += 1;}
                else if (high > 85) {score -= 2;}
                else {score -= 2;}
            }

            case TANK_TOP -> {
                if (high >= 85) {score += 4;}
                else if (high >= 75) {score += 3;}
                else if (high >= 65) {score += 1;}
                else {score -= 4;}

                if (low < 55) {score -= 2;}
            }

            case SWEATER -> {
                if (high < 45) {score += 4;}
                else if (high < 55) {score += 3;}
                else if (high < 65) {score += 2;}
                else if (high < 75) {score -= 1;}
                else {score -= 3;}
            }

            case HOODIE -> {
                if (high < 50) {score += 4;}
                else if (high < 60) {score += 3;}
                else if (high < 70) {score += 2;}
                else if (high < 80) {score -= 1;}
                else {score -= 3;}

                if (low < 40) {score += 1;}
            }
        }

    // Add fabric weather score
    score += calculateFabricWeatherScore(shirt.getFabric(), weather);

    return score;
}

    public static int calculateShoeWeatherScore(Shoes shoes, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();
        double gradient = weather.getGradientF();

        switch (shoes.getShoeType()) {

            case SNEAKERS -> {
                if (high >= 55 && high <= 80) {score += 4;}
                else if (high >= 40 && high < 55) {score += 2;}
                else if (high > 80 && high <= 90) {score += 2;}
                else if (high > 90) {score -= 1;}
                else {score -= 2;}

                if (rain >= 5) {score -= 2;}
            }

            case BOOTS -> {
                if (high < 45) {score += 4;}
                else if (high < 60) {score += 3;}
                else if (high < 70) {score += 1;}
                else {score -= 2;}

                if (rain >= 5) {score += 1;}
            }

            case SANDALS -> {
                if (high >= 80) {score += 4;}
                else if (high >= 70) {score += 3;}
                else if (high >= 60) {score += 1;}
                else {score -= 4;}

                if (rain >= 5) {score -= 2;}
                if (low < 50) {score -= 2;}
            }

            case DRESS_SHOES -> {
                if (high >= 55 && high <= 75) {score += 4;}
                else if (high >= 45 && high < 55) {score += 2;}
                else if (high > 75 && high <= 85) {score += 1;}
                else if (high > 85) {score -= 2;}
                else {score -= 2;}

                if (rain >= 5) {score -= 2;}
            }

            case RUNNING_SHOES -> {
                if (high >= 50 && high <= 75) {score += 4;}
                else if (high >= 40 && high < 50) {score += 2;}
                else if (high > 75 && high <= 90) {score += 2;}
                else if (high > 90) {score -= 1;}
                else {score -= 2;}

                if (rain >= 5) {score -= 2;}
            }

            case LOAFERS -> {
                if (high >= 60 && high <= 80) {score += 4;}
                else if (high >= 50 && high < 60) {score += 2;}
                else if (high > 80 && high <= 90) {score += 1;}
                else if (high > 90) {score -= 2;}
                else {score -= 2;}

                if (rain >= 5) {score -= 2;}
            }
        }

        // Add fabric weather score
        score += calculateFabricWeatherScore(shoes.getFabric(), weather);

        return score;
    }
    
    public static int calculateSocksWeatherScore(Socks socks, WeatherData weather) {

        int score = 0;

        double high = weather.getHighF();
        double low = weather.getLowF();
        double rain = weather.getPrecipitationMm();
        double gradient = weather.getGradientF();

        switch (socks.getSocksType()) {

            case ANKLE -> {
                if (high >= 65 && high <= 85) {score += 4;}
                else if (high >= 55 && high < 65) {score += 2;}
                else if (high > 85) {score += 1;}
                else {score -= 2;}

                if (low < 45) {score -= 2;}
            }

            case CREW -> {
                if (high >= 45 && high <= 70) {score += 4;}
                else if (high > 70 && high <= 80) {score += 2;}
                else if (high > 80) {score -= 2;}
                else {score += 1;}

                if (low < 40) {score += 1;}
            }

            case KNEE_HIGH -> {
                if (high < 55) {score += 4;}
                else if (high < 65) {score += 3;}
                else if (high < 75) {score += 1;}
                else {score -= 3;}
            }

            case NO_SHOW -> {
                if (high >= 70 && high <= 90) {score += 4;}
                else if (high >= 60 && high < 70) {score += 2;}
                else if (high > 90) {score += 1;}
                else {score -= 3;}

                if (low < 50) {score -= 2;}
            }

            case COMPRESSION -> {
                if (high >= 50 && high <= 80) {score += 3;}
                else if (high >= 40 && high < 50) {score += 2;}
                else if (high > 80 && high <= 90) {score += 1;}
                else if (high > 90) {score -= 2;}
                else {score -= 1;}
            }
        }

        return score;
    }
    
}
