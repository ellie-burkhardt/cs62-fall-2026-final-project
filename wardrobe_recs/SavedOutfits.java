/**
 * Users Serializable. Didn't know how to do it. Read a bunch of documentation. 
 * Code is based on link below. 
 * 
 *  - https://www.geeksforgeeks.org/java/serializable-interface-in-java/
 *  
 *          - Ellie
 * 
 * 
 * //TOD0: add functionality to store the date
 */

package wardrobe_recs;
import java.util.ArrayList;
import java.lang.StringBuilder;
import java.io.*;

public class SavedOutfits implements Serializable {
    
    private ArrayList<Outfit> saved = new ArrayList<>();
    private String filename;

    // Constructor
    public SavedOutfits(String username) {

        filename = username + "_savedOutfits.txt";
        File file = new File(filename);

        if (file.exists() && file.length() > 0) {

            try (FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis)) {

                saved = (ArrayList<Outfit>) ois.readObject();

            }
            catch (IOException | ClassNotFoundException e) {
                System.out.println("An error occurred loading the SavedOutfits file");
                e.printStackTrace();
            }
        }
        else {
            saved = new ArrayList<>();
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


    /* Code used for testing
    public static void main(String[] args) {

        // Tests

        String username = "ellie";

        SavedOutfits test = new SavedOutfits(username);

        // file loads?
        System.out.println("Filename: " + test.filename);
        System.out.println("Is saved empty? " + test.isEmpty());

        // number of saved outfits
        System.out.println("Number of saved outfits: " + test.saved.size());

        // print outfits
        System.out.println("Saved outfits:");
        System.out.println(test.toString());
    }
    */

}
