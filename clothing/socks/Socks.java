package clothing.socks;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;

/**
 * Represents a pair of socks, such as a anke or crew. Extends the Clothing 
 * class and includes an socks-specific type in addition to general clothing 
 * characteristics.
 * 
 * @author Ellie
 */
public class Socks extends Clothing{
    // Instance variables 
    private SocksType socksType; 

    private Fabric fabric; 
    private Weight weight;
    private Color color; 
    private Vibe vibe; 

    // Constructor
    public Socks(SocksType socksType, Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        super(fabric, weight, color, vibe, level);
        this.socksType = socksType;
        this.fabric = fabric; 
        this.weight = weight;
        this.color = color; 
        this.vibe = vibe; 
    }

    /**
     * Getter for the type of Socks
     * @return socksType
     */
    public SocksType getSocksType() {
        return socksType;
    }

    @Override
    public String getSubtype() {
        String name = socksType.name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    @Override
    public String getType() {
        return "Sock";
    }

    @Override
    public String toString() {
        return color + " " + socksType.toString()
                + " | " + fabric
                + " | " + weight
                + " | Vibe: " + vibe;
    }

    // main method for tests
    public static void main(String[] args){
        Fabric fabric = Fabric.COTTON;
        Vibe vibe = Vibe.FORMAL;
        Weight weight = Weight.HEAVYWEIGHT;
        Color color = Color.BLUE;
        ActivityLevel level = ActivityLevel.HIGH;
    
        Socks newpiece = new Socks(SocksType.COMPRESSION,fabric,weight,color,vibe, level);
        System.out.println(newpiece.getType());
        System.out.println(newpiece.getSocksType());
        System.out.println(newpiece.getColor());
        System.out.println(newpiece.getFabric());
        System.out.println(newpiece.getVibe());
        System.out.println(newpiece.getWeight());

    }
}
