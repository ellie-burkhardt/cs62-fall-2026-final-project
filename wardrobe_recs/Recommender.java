package wardrobe_recs;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import clothing.general.Clothing;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;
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

        List<WeatherData> Weather_Data = wl.loadFromFile("/Downloads/cs62/workspace/cs62-fall-2026-final-project/data/processed/claremont_weather_data.txt");

        WeatherData wd = wl.getData(date);

        Outfit returnedOutfit;

        // store each type of clothes in their own list
        outerlist = w.getClothing("outerwear");
        pantslist = w.getClothing("pants");
        shirtlist = w.getClothing("shirt");
        shoeslist = w.getClothing("shoes");
        sockslist = w.getClothing("socks");

        ArrayList<ArrayList<Clothing>> bigList = new ArrayList<>(List.of(outerlist, pantslist, shirtlist, shoeslist, sockslist));
        
        // remove all that aren't matching the vibe
        for (ArrayList<Clothing> list : bigList){
            for (Clothing c : list){
                if (!(c.getVibe().equals(v))){
                    w.removeClothing(c);
                }
            }
        }


    }

    public static Pants pickPants(WeatherData weather){

        // TODO: Figure out how to iterate through the pants
        // TODO: also, think about how to handle edge cases where there might not be a pant that matches all the specifications

        // Placeholders so I dont have to look at the ugly red lines 
        PantsType type;
        Fabric fabric;
        Weight weight;

        // Pants weight against temperature and wind
        if (weather.getLowF() <= 35 || weather.getWindMph() >= 20) {
            weight = Weight.HEAVYWEIGHT;
        } 
        else if (weather.getLowF() <= 60) {weight = Weight.MIDWEIGHT; } 
        else {weight = Weight.LIGHTWEIGHT;}

        // Determine pants type
        if (weather.getHighF() >= 80) {type = PantsType.SHORTS;}
        else if (weather.getLowF() <= 35) {type = PantsType.SWEATPANTS;} 
        else if (weather.getHighF() <= 65) {type = PantsType.JEANS;} 
        else {type = PantsType.KHAKIS;}

        // Determine fabric
        if (weather.getLowF() <= 35) {
            fabric = Fabric.WOOL;
        } 
        else if (weather.isRainy() || weather.getHumidityPercent() >= 75) {
            fabric = Fabric.POLYESTER;
        } 
        else if (weather.getHighF() >= 80) {
            fabric = Fabric.LINEN;
        } 
        else {
            fabric = Fabric.COTTON;
        }

        // another placeholder
        return null;
    }
}
