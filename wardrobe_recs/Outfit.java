package wardrobe_recs;

import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;

// Represents a complete five-piece outfit paired with a day's weather
public class Outfit {

    private Outerwear outer;
    private Pants pants;
    private Shirt shirt;
    private Shoes shoes;
    private Socks socks;
    private WeatherData dayData;

    public Outfit(Outerwear o, Pants p, Shirt s1, Shoes s2, Socks s3, WeatherData data) {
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

    @Override
    public String toString() {
        return "\nYour Outfit: \n" +
                " Outerwear: " + outer + "\n" +
                " Top: " + shirt + "\n" +
                " Bottoms: " + pants + "\n" +
                " Shoes: " + shoes + "\n" +
                " Socks: " + socks;
    }
}