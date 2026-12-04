package wardrobe_recs;
import java.util.ArrayList;
import java.lang.StringBuilder;


public class SavedOutfits {
    
    private ArrayList<Outfit> saved;
    


    // Constructor
    public SavedOutfits() {
        saved = new ArrayList<Outfit>();
    }

    /**
     * Adds an outfit to saved
     * @param Outfit O
     */
    public void add(Outfit O) {
        saved.add(O);
    }
    
    /**
     * 
     * @return whether our list of saved outfits is empty
     */
    public boolean isEmpty() {
        if (saved.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
    }

    /**    
     * 
     * @return a String version of the List of saved outfits
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        int i = 1;

        for (Outfit o : saved) {
           s.append(i + ":"+ o.toString()+ "\n");
        }

        return s.toString();
    }
}
