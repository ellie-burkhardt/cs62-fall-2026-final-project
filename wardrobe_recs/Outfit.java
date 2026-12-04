package wardrobe_recs;

import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;


public class Outfit {
    
    private Outerwear outer;
    private Pants pants;
    private Shirt shirt;
    private Shoes shoes;
    private Socks socks;
    private WeatherData dayData;

    public Outfit(Outerwear o, Pants p, Shirt s1, Shoes s2, Socks s3, WeatherData data){
        outer = o;
        pants = p;
        shirt = s1;
        shoes = s2;
        socks = s3;
        dayData = data;
    }

    public Outerwear getOuter() { 
        return outer; 
    }

    public Pants getPants() {
        return pants; 
        }

    public Shirt getShirt() {
        return shirt; 
        }

    public Shoes getShoes() {
        return shoes; 
        }
        
    public Socks getSocks() { 
        return socks; 
    }

    public WeatherData getWeatherForOutfit() {
        return dayData;
    }

    @Override 
    public String toString() {
        return "\n Outerwear:" + outer + 
                "\n Shirt:" + shirt + 
                "\n Pants:" + pants + 
                "\n Socks:" + socks + 
                "\n Shoes:" + shoes + 
                "\n Weather for the Day:" + dayData.toString();
            
    }

}
