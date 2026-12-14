/**
 * Stores a user's saved outfits, organized by date
 * 
 * I used Serializable. Didn't know how to do it. Read a bunch of documentation. 
 * Code is HEAVILY based on the GeeksForGeeks example. 
 * 
 *  - https://www.geeksforgeeks.org/java/serializable-interface-in-java/
 *  - https://docs.oracle.com/javase/8/docs/api/java/io/Serializable.html
 *  
 * @author Maddie + Ellie
 *
 */

package wardrobe_recs;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.StringBuilder;
import java.time.LocalDate;
import java.io.*;

public class SavedOutfits implements Serializable {
    
    private HashMap<LocalDate, ArrayList<Outfit>> saved = new HashMap<>();
    private String filename;

    // Constructor
    public SavedOutfits(String username) {

        // create the wardrobes directory IF THEY DONT ALREADY EXIST
        File directory = new File("data/wardrobes");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // update that file path
        filename = "data/wardrobes/" + username + "_savedOutfits.txt";

        File file = new File(filename);

        if (file.exists() && file.length() > 0) {

            try (FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis)) {

                saved = (HashMap<LocalDate, ArrayList<Outfit>>) ois.readObject();

            }
            catch (IOException | ClassNotFoundException e) {
                System.out.println("An error occurred loading the SavedOutfits file");
                e.printStackTrace();
            }
        }
        else {
            saved = new HashMap<>();
        }
    }

    /**
     * Adds an outfit to saved
     * @param Outfit outfit
     */
    public void add(LocalDate date, Outfit outfit) {

        saved.putIfAbsent(date, new ArrayList<>());
        saved.get(date).add(outfit);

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
     * Checks whether the collection contains any saved outfits
     * @return whether our list of saved outfits is empty
     */
    public boolean isEmpty() {
        return saved.isEmpty();
    }

    /**    
     * Creates a formatted string representation of all saved outfits, organized by 
     * date
     * @return a String version of the List of saved outfits
     */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        System.out.println("You have " + saved.size() + " saved dates\n");

        for (LocalDate date : saved.keySet()) {
            sb.append("Date: ").append(date).append("\n");
            int i = 1;

            for (Outfit o : saved.get(date)) {
                sb.append("Outfit #").append(i).append(":\n");
                sb.append(o.toString()).append("\n");
                i++;
            }

        }

        return sb.toString();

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
