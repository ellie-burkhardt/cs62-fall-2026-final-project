package wardrobe_recs;

import java.util.ArrayList;
import java.lang.StringBuilder;

// Keeps track of outfits the user chose to save during their session
public class SavedOutfits {

    private ArrayList<Outfit> saved;

    // Constructor
    public SavedOutfits() {
        saved = new ArrayList<>();
    }

    /**
     * Adds an outfit to the saved list.
     *
     * @param o outfit to save
     */
    public void add(Outfit o) {
        saved.add(o);
    }

    /**
     * Checks whether any outfits have been saved yet.
     *
     * @return true if the saved list is empty
     */
    public boolean isEmpty() {
        if (saved.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Formats all saved outfits into a numbered string.
     *
     * @return string version of the saved outfits list
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        int i = 1;

        for (Outfit o : saved) {
            // Increment i so each saved outfit gets its own number
            s.append(i++ + ":" + o.toString() + "\n");
        }

        return s.toString();
    }
}