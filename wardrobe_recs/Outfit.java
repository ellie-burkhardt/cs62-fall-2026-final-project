package wardrobe_recs;

import clothing.general.ActivityLevel;
import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;
import java.io.Serializable;

/**
 * Represents a complete outfit of outerwear, pants, a shirt, shoes, and socks. An 
 * outfit also stores the activity level and weather conditions associated with the 
 * outfit. 
 * 
 * @Author Maddie + edits from Ellie
 */
public class Outfit implements Serializable {
    
    private Outerwear outer;
    private Pants pants;
    private Shirt shirt;
    private Shoes shoes;
    private Socks socks;
    private ActivityLevel activity; 
    private WeatherData dayData;

    public Outfit(Outerwear o, Pants p, Shirt s1, Shoes s2, Socks s3, WeatherData data, ActivityLevel a){
        outer = o;
        pants = p;
        shirt = s1;
        shoes = s2;
        socks = s3;
        activity = a; 
        dayData = data;
    }

    /**
     * Returns the outerwear component
     * @return the outfit's outerwear
     */
    public Outerwear getOuter() { 
        return outer; 
    }

    /**
     * Returns the pants component
     * @return the outfit's pants
     */
    public Pants getPants() {
        return pants; 
    }

    /**
     * Returns the shirt component
     * @return the outfit's shirt
     */
    public Shirt getShirt() {
        return shirt; 
    }

    /**
     * Returns the shoes component
     * @return the outfit's shoes
     */
    public Shoes getShoes() {
        return shoes; 
    }
        
    /**
     * Returns the socks component
     * @return the outfit's socks
     */
    public Socks getSocks() { 
        return socks; 
    }

    @Override
    public String toString() {
        return  "   Outerwear: " + outer + "\n" +
                "   Top: " + shirt + "\n" +
                "   Bottoms: " + pants + "\n" +
                "   Shoes: " + shoes + "\n" +
                "   Socks: " + socks;
    }


}
