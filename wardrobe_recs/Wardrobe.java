package wardrobe_recs;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.ArrayList;
import java.util.Scanner;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.Color;
import clothing.general.Fabric;
import clothing.general.Vibe;
import clothing.general.Weight;
import clothing.outerwear.Outerwear;
import clothing.outerwear.OuterwearType;
import clothing.pants.Pants;
import clothing.pants.PantsType;
import clothing.shirts.ShirtType;
import clothing.shirts.Shirt;
import clothing.shoes.Shoes;
import clothing.shoes.ShoeType;
import clothing.socks.Socks;
import clothing.socks.SocksType;

import java.lang.StringBuilder;



public class Wardrobe {

    // Instance variable
    private HashMap<String, ArrayList<Clothing>> clothes;

    // Constructor
    public Wardrobe() {
        clothes = new HashMap<>();
    }

    /**
     * Add clothing items to the HashMap
     * 
     * @param clothing
     */
    public void addClothing (Clothing clothing){
        String type = clothing.getType(); 

        // Add a new array list if the type of clothing is not present in the HashMap
        // BONUS: fun little .putIfAbsent method from HashMap documentation
        clothes.putIfAbsent(type, new ArrayList<>());
        clothes.get(type).add(clothing);

    }

    /**
     * Removes clothing from the HashMap if it exists
     * 
     * @param clothing
     */
    public void removeClothing(Clothing clothing){
        String type = clothing.getType(); 

        // Check to make sure that the HashMap contains the clothing item
        if (clothes.containsKey(type)){
            // Remove
            clothes.get(type).remove(clothing);
        }
    }

    /**
     * Returns an ArrayList of all the clothes of a particular type
     * 
     * @param type
     * @return the ArrayList of the clothing type
     */
    public ArrayList<Clothing> getClothing(String type) {
        if (clothes.containsKey(type)) {
            return clothes.get(type);
        }

        return new ArrayList<>();
    }

    /**
     * Returns the total number of clothes
     * @return number of clothes
     */
    public int getTotalClothing() {
        int total = 0;

        for (ArrayList<Clothing> list : clothes.values()) {
            total += list.size();
        }

        return total;
    }

    /**
     * 
     * @return whether the closet is empty
     */
    public boolean isEmpty() {
        if (clothes.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
    }

    /**    
     * TODO: Fix this, it returns the item codes
     * toString method that prints out all clothes separated by category
     */
    @Override 
    public String toString(){
        StringBuilder sb = new StringBuilder();
        String newline = System.lineSeparator();
        sb.append("Total number of clothing items :" + this.getTotalClothing() + "\n");
        
        for (HashMap.Entry<String, ArrayList<Clothing>> entry : clothes.entrySet()) {
            sb.append(entry.getKey()).append(":").append(newline);

            for (Clothing item : entry.getValue()) {
                sb.append("- ").append(item).append(newline);
            }
        }

        return sb.toString();
    
    }

            
    public static void main(String[] args){
        Outerwear outer1 = new Outerwear(OuterwearType.JACKET, Fabric.DENIM, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.FORMAL, ActivityLevel.MEDIUM); 
        Pants pants1 = new Pants(PantsType.JEANS, Fabric.LINEN, Weight.LIGHTWEIGHT,Color.BROWN, Vibe.FORMAL, ActivityLevel.HIGH);
        Shirt shirt1 = new Shirt(ShirtType.POLO, Fabric.DENIM, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.FORMAL, ActivityLevel.MEDIUM); 
        Shoes shoe1 = new Shoes(ShoeType.SANDALS, Fabric.DENIM, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.FORMAL, ActivityLevel.MEDIUM);     
        Socks socks1 = new Socks(SocksType.KNEE_HIGH, Fabric.DENIM, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.FORMAL, ActivityLevel.MEDIUM); 

        Wardrobe w = new Wardrobe();

        w.addClothing(outer1);
        w.addClothing(socks1);
        w.addClothing(shoe1);
        w.addClothing(shirt1);
        w.addClothing(pants1);

        System.out.println(w.toString());

        
    } 

   


}
