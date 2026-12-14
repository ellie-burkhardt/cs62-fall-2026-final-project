package clothing.general;

import java.io.Serializable; 

public abstract class Clothing implements Serializable {
    
    // Instance variables 
    // private ClothingType type;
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
     *  Gets activity level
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

    public void setFabric(Fabric fabric) {
        this.fabric = fabric;
    }

    public void setWeight(Weight weight) {
        this.weight = weight;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setVibe(Vibe vibe) {
        this.vibe = vibe;
    }

    @Override
    public String toString() {
        return color + " " + getType()
                + " | " + fabric
                + " | " + weight
                + " | Vibe: " + vibe;
    }

    public void setActivityLevel (ActivityLevel level){
        this.level = level;
    }

   
}
