package clothing.outerwear;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;

/**
 * Represents a piece of outerwear, such as a coat or jacket. Extends the Clothing 
 * class and includes an outerwear-specific type in addition to general clothing 
 * characteristics.
 * 
 * @author Ellie
 */
public class Outerwear extends Clothing {
    
    // Instance variables 
    private OuterwearType outerwearType;

    private Fabric fabric; 
    private Weight weight;
    private Color color; 
    private Vibe vibe; 

    // Constructor
    public Outerwear(OuterwearType outerwearType, Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        super(fabric, weight, color, vibe, level);
        this.outerwearType = outerwearType;
        this.fabric = fabric; 
        this.weight = weight;
        this.color = color; 
        this.vibe = vibe; 
    }

    /**
     * Getter for the type of outerwear
     * @return outerwearType
     */
    public OuterwearType getOuterwearType() {
        return outerwearType;
    }

    @Override
    public String getSubtype() {
        String name = outerwearType.name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }


    @Override
    public String getType() {
        return "Outerwear";
    }

    @Override
    public String toString() {
        return color + " " + outerwearType.toString()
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
    
        Outerwear newpiece = new Outerwear(OuterwearType.COAT,fabric,weight,color,vibe,level);
        System.out.println(newpiece.getType());
        System.out.println(newpiece.getOuterwearType());
        System.out.println(newpiece.getColor());
        System.out.println(newpiece.getFabric());
        System.out.println(newpiece.getVibe());
        System.out.println(newpiece.getWeight());
        System.out.println(newpiece.getActivityLevel());
        System.out.println(newpiece.toString());

    }
}