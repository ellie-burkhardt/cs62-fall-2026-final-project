package clothing.shoes;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;

/**
 * Represents a pair of shoes, such as a sneakers or flats. Extends the Clothing 
 * class and includes an shoes-specific type in addition to general clothing 
 * characteristics.
 * 
 * @author Ellie
 */
public class Shoes extends Clothing{
    // Instance variables 
    private ShoeType shoeType; 

    private Fabric fabric; 
    private Weight weight;
    private Color color; 
    private Vibe vibe; 

    // Constructor
    public Shoes(ShoeType shoeType, Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        super(fabric, weight, color, vibe, level);
        this.shoeType = shoeType;
        this.fabric = fabric; 
        this.weight = weight;
        this.color = color; 
        this.vibe = vibe; 
    }

    /**
     * Getter for the type of shoe
     * @return shoeType
     */
    public ShoeType getShoeType() {
        return shoeType;
    }

    @Override
    public String getSubtype() {
        String name = shoeType.name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    @Override
    public String getType() {
        return "Shoe";
    }

    @Override
    public String toString() {
        return color + " " + shoeType.toString()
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
    
        Shoes newpiece = new Shoes(ShoeType.LOAFERS,fabric,weight,color,vibe,level);
        System.out.println(newpiece.getType());
        System.out.println(newpiece.getShoeType());
        System.out.println(newpiece.getColor());
        System.out.println(newpiece.getFabric());
        System.out.println(newpiece.getVibe());
        System.out.println(newpiece.getWeight());
        System.out.println(newpiece.getActivityLevel());

}
}
