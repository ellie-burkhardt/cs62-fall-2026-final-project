package wardrobe_recs;
import java.util.ArrayList;
import java.lang.StringBuilder;


public class SavedOutfits {
    
    private ArrayList<Outfit> saved;
    


    // Constructor
    public SavedOutfits() {
        saved = new ArrayList<Outfit>();
    }

    // Add an outfit to saved
    public void add(Outfit O) {
        saved.add(O);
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
