package wardrobe_recs;

import java.util.ArrayList;

// Stores the outfits a user decides to keep during their current session
public class SavedOutfits {

    private ArrayList<Outfit> saved;

    // Constructor
    public SavedOutfits() {
        saved = new ArrayList<>();
    }

    /**
     * Adds a recommended outfit (along with its weather and occasion context) to the list.
     *
     * @param o outfit to save
     */
    public void add(Outfit o) {
        if (o != null) {
            saved.add(o);
        }
    }

    /**
     * Checks whether any outfits have been saved yet.
     *
     * @return true if no outfits are saved
     */
    public boolean isEmpty() {
        return saved.isEmpty();
    }

    /**
     * Prints each saved outfit with its number, weather conditions, vibe, and activity level.
     *
     * @return formatted string of all saved outfits
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("Saved Outfits (").append(saved.size()).append("):\n");

        int i = 1;
        for (Outfit o : saved) {
            s.append(i++).append(":").append(o.toString()).append("\n\n");
        }

        return s.toString();
    }
}