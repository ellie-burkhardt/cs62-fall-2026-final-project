package wardrobe_recs;

import clothing.general.ActivityLevel;
import clothing.general.Vibe;
import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;

// Bundles a 5-piece outfit with the weather, vibe, and activity level it was picked for
public class Outfit {

    private Outerwear outer;
    private Pants pants;
    private Shirt shirt;
    private Shoes shoes;
    private Socks socks;
    private WeatherData dayData;
    private Vibe vibe;
    private ActivityLevel activityLevel;

    // Constructor used when weather, vibe, and activity level are all known
    public Outfit(Outerwear o, Pants p, Shirt s1, Shoes s2, Socks s3,
            WeatherData data, Vibe vibe, ActivityLevel activityLevel) {
        outer = o;
        pants = p;
        shirt = s1;
        shoes = s2;
        socks = s3;
        dayData = data;
        this.vibe = vibe;
        this.activityLevel = activityLevel;
    }

    // Overloaded constructor kept for backwards compatibility
    public Outfit(Outerwear o, Pants p, Shirt s1, Shoes s2, Socks s3, WeatherData data) {
        this(o, p, s1, s2, s3, data, null, null);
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

    public WeatherData getDayData() {
        return dayData;
    }

    public Vibe getVibe() {
        return vibe;
    }

    public ActivityLevel getActivityLevel() {
        return activityLevel;
    }

    // Builds a quick summary of why this outfit was recommended
    public String getContextSummary() {
        StringBuilder context = new StringBuilder();

        if (dayData != null) {
            context.append(dayData.getDate())
                    .append(" | High: ").append(dayData.getHighF()).append("°F")
                    .append(", Low: ").append(dayData.getLowF()).append("°F")
                    .append(", Rain: ").append(dayData.getPrecipitationMm()).append("mm");
        }

        if (vibe != null) {
            if (context.length() > 0) {
                context.append(" | ");
            }
            context.append("Vibe: ").append(vibe);
        }

        if (activityLevel != null) {
            if (context.length() > 0) {
                context.append(" | ");
            }
            context.append("Activity: ").append(activityLevel);
        }

        return context.toString();
    }

    @Override
    public String toString() {
        String context = getContextSummary();
        String header = context.isEmpty()
                ? "\nYour Outfit:\n"
                : "\nYour Outfit (" + context + "):\n";

        return header +
                " Outerwear: " + outer + "\n" +
                " Top: " + shirt + "\n" +
                " Bottoms: " + pants + "\n" +
                " Shoes: " + shoes + "\n" +
                " Socks: " + socks;
    }
}