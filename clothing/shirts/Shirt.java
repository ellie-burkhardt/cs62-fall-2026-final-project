package clothing.shirts;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;

/**
 * Represents a shirt, such as a polo or hoodie. Extends the Clothing 
 * class and includes an shirt-specific type in addition to general clothing 
 * characteristics.
 * 
 * @author Ellie
 */
public class Shirt extends Clothing {

    // Instance variables 
    private ShirtType shirtType; 

    private Fabric fabric; 
    private Weight weight;
    private Color color; 
    private Vibe vibe; 

    // Constructor
    public Shirt(ShirtType shirtType, Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        super(fabric, weight, color, vibe, level);
        this.shirtType = shirtType;
        this.fabric = fabric; 
        this.weight = weight;
        this.color = color; 
        this.vibe = vibe; 
    }

    /**
     * Getter for the type of shirt
     * @return shirtType
     */
    public ShirtType getShirtType() {
        return shirtType;
    }

    @Override
    public String getSubtype() {
        String name = shirtType.name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    @Override
    public String getType() {
        return "Shirt";
    }

    @Override
    public String toString() {
        return color + " " + shirtType.toString()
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
    
        Shirt newpiece = new Shirt(ShirtType.BUTTON_UP,fabric,weight,color,vibe, level);
        System.out.println(newpiece.getType());
        System.out.println(newpiece.getShirtType());
        System.out.println(newpiece.getColor());
        System.out.println(newpiece.getFabric());
        System.out.println(newpiece.getVibe());
        System.out.println(newpiece.getWeight());
        System.out.println(newpiece.getActivityLevel());

}
}
