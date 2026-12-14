/**
 * Serializable was implemented in this program. I was too exhausted from 
 * writing the file mechanisms and wanted a simpler way to store the outfits. 
 * So, I googled how to do this and found the GeeksForGeeks documentation for 
 * this method. The documentation I used can be found here: 
 * 
 *  - https://www.geeksforgeeks.org/java/serializable-interface-in-java/
 *      - my code is VERY MUCH based on the example code here 
 *  - https://docs.oracle.com/javase/8/docs/api/java/io/Serializable.html
 * 
 *          - Ellie
 * 
 * 
 * //TOD0: fix the null thing and add functionality to store the date
 */

package wardrobe_recs;
import java.util.ArrayList;
import java.util.Scanner;
import java.lang.StringBuilder;
import java.io.*;


public class SavedOutfits {
    
    private ArrayList<Outfit> saved;
    private String filename;

    // Constructor
    public SavedOutfits(String username) {

        filename = username + "_savedOutfits.txt";
        File file = new File(filename);
       
        if (file.exists()) {

            try{
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);

                saved = (ArrayList<Outfit>) ois.readObject();

                ois.close();
            }
            catch (IOException | ClassNotFoundException e){
                System.out.println("An error occured loading the SavedOutfits file");
            }
            

        }
        else {
            saved = new ArrayList<Outfit>();
        }

    }

    /**
     * Adds an outfit to saved
     * @param Outfit O
     */
    public void add(Outfit O) {

        saved.add(O);

        // save the updated list!
        try{
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(saved);

            oos.close();
        }
        catch (IOException e){
            System.out.println("An error occured loading the SavedOutfits file");
        }
        
    }
    
    /**
     * 
     * @return whether our list of saved outfits is empty
     */
    public boolean isEmpty() {
        return saved.isEmpty();
    }

    /**    
     * 
     * @return a String version of the List of saved outfits
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        int i = 1;

        System.out.println("You have " + saved.size() + " saved outfits");

        for (Outfit o : saved) {
           s.append("Outfit #" + i + ":"+ o.toString()+ "\n");
           i++; 
        }

        return s.toString();
    }
}
