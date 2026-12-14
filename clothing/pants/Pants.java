package clothing.pants;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;

/**
 * Represents pants, such as a jeans or khakis. Extends the Clothing 
 * class and includes an pants-specific type in addition to general clothing 
 * characteristics.
 * 
 * @author Ellie
 */
public class Pants extends Clothing{
    
    // Instance variables 
    private PantsType pantsType; 

    private Fabric fabric; 
    private Weight weight;
    private Color color; 
    private Vibe vibe; 

    // Constructor
    public Pants(PantsType pantsType, Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        super(fabric, weight, color, vibe, level);
        this.pantsType = pantsType;
        this.fabric = fabric; 
        this.weight = weight;
        this.color = color; 
        this.vibe = vibe; 
    }

    /**
     * Getter for the type of pants
     * @return pantsType
     */
    public PantsType getPantsType() {
        return pantsType;
    }

    @Override
    public String getSubtype() {
        String name = pantsType.name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    @Override
    public String getType() {
        return "Pants";
    }

    @Override
    public String toString() {
        return color + " " + pantsType.toString()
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
    
        Pants newpiece = new Pants(PantsType.KHAKIS,fabric,weight,color,vibe,level);
        System.out.println(newpiece.getType());
        System.out.println(newpiece.getPantsType());
        System.out.println(newpiece.getColor());
        System.out.println(newpiece.getFabric());
        System.out.println(newpiece.getVibe());
        System.out.println(newpiece.getWeight());
        System.out.println(newpiece.getActivityLevel());

}
    
}
