package clothing.general;

import java.io.Serializable; 

/**
 * This class represents a general piece of clothing. It serves as an abstract 
 * parent class for specific types of clothing. It stores common attributes 
 * shared by all clothing items, including fabric, weight, color, vibe, and 
 * activity level.
 * 
 * Subclasses must implement methods to identify the clothing type and subtype. 
 * 
 * @author Ellie
 */

public abstract class Clothing implements Serializable {
    
    // Instance variables 
    private Fabric fabric;
    private Weight weight;
    private Color color;
    private Vibe vibe;
    private ActivityLevel level;


    // Constructor
    public Clothing(Fabric fabric, Weight weight, Color color, Vibe vibe, ActivityLevel level) {
        // this.type = type;
        this.fabric = fabric;
        this.weight = weight;
        this.color = color;
        this.vibe = vibe;
        this.level = level;
 
    }

    // abstract methods for clothing sub-types
    public abstract String getType();
    public abstract String getSubtype();

    /**
     * Gets clothing fabric
     * @return clothing fabric
     */
    public Fabric getFabric() {
        return fabric;
    }

    /**
     * Gets clothing weight 
     * @return clothing weight
     */
    public Weight getWeight() {
        return weight;
    }

    /**
     * Gets clothing color
     * @return clothing color
     */
    public Color getColor() {
        return color;
    }


    /**
     * Gets activity level
     * @return activity level of item
     */
    public ActivityLevel getActivityLevel() {
        return level;
    }

    /**
     * Gets clothing vibe 
     * @return clothing vibe
     */
    public Vibe getVibe() {
        return vibe;
    }

    /**
     * Sets the fabric type of the clothing item
     * @param fabric
     */
    public void setFabric(Fabric fabric) {
        this.fabric = fabric;
    }

    /**
     * Sets the weight of the clothing item
     * @param weight
     */
    public void setWeight(Weight weight) {
        this.weight = weight;
    }

    /**
     * Sets the color of the clothing item
     * @param color
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Sets the vibe of the clothing item
     * @param vibe
     */
    public void setVibe(Vibe vibe) {
        this.vibe = vibe;
    }

    /**
     * Sets the activity level of the clothing
     * @param level
     */
    public void setActivityLevel (ActivityLevel level){
        this.level = level;
    }

    @Override
    public String toString() {
        return color + " " + getType()
                + " | " + fabric
                + " | " + weight
                + " | Vibe: " + vibe;
    }

}
