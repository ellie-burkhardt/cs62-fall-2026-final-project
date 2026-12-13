package wardrobe_recs;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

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
import clothing.shirts.Shirt;
import clothing.shirts.ShirtType;
import clothing.shoes.ShoeType;
import clothing.shoes.Shoes;
import clothing.socks.Socks;
import clothing.socks.SocksType;

import java.io.IOException;
import java.lang.StringBuilder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Wardrobe {

    // Instance variable
    private HashMap<String, ArrayList<Clothing>> clothes;

    // Constructor
    public Wardrobe() {
        clothes = new HashMap<>();
    }

    // Builds the right Clothing subclass from a pipe-delimited row
    private static Clothing createClothing(String[] fields) {

        String category = fields[0].trim().toLowerCase();
        String subtype = fields[1].trim();

        Fabric fabric = Fabric.valueOf(fields[2].trim());
        Weight weight = Weight.valueOf(fields[3].trim());
        Color color = Color.valueOf(fields[4].trim());
        Vibe vibe = Vibe.valueOf(fields[5].trim());

        ActivityLevel activityLevel = ActivityLevel.MEDIUM;

        if (fields.length > 6) {
            activityLevel = ActivityLevel.valueOf(fields[6].trim());
        }

        return switch (category) {

            case "outerwear" -> new Outerwear(
                    OuterwearType.valueOf(subtype), fabric, weight, color, vibe, activityLevel
            );

            case "pants" -> new Pants(
                    PantsType.valueOf(subtype),
                    fabric, weight, color, vibe, activityLevel
            );

            case "shirt", "shirts" -> new Shirt(
                    ShirtType.valueOf(subtype),
                    fabric, weight, color, vibe, activityLevel
            );

            case "shoe", "shoes" -> new Shoes(
                    ShoeType.valueOf(subtype),
                    fabric, weight, color, vibe, activityLevel
            );

            case "sock", "socks" -> new Socks(
                    SocksType.valueOf(subtype),
                    fabric, weight, color, vibe, activityLevel
            );

            default -> throw new IllegalArgumentException(
                    "Unknown clothing type: " + fields[0]
            );
        };
    }

    /**
     * Add clothing items to the HashMap.
     *
     * @param clothing item to add
     */
    public void addClothing(Clothing clothing) {
        String type = clothing.getType();

        // delete
        System.out.println("Adding clothing with type: " + type);

        // Add a new array list if the type of clothing is not present in the HashMap
        // BONUS: fun little .putIfAbsent method from HashMap documentation
        clothes.putIfAbsent(type, new ArrayList<>());
        clothes.get(type).add(clothing);
    }

    /**
     * Removes clothing from the HashMap if it exists.
     *
     * @param clothing item to remove
     */
    public void removeClothing(Clothing clothing) {
        String type = clothing.getType();

        // Check to make sure that the HashMap contains the clothing item
        if (clothes.containsKey(type)) {
            // Remove
            clothes.get(type).remove(clothing);
        }
    }

    /**
     * Returns an ArrayList of all the clothes of a particular type.
     *
     * @param type clothing category name
     * @return the ArrayList of the clothing type
     */
    public ArrayList<Clothing> getClothing(String type) {

        if (clothes.containsKey(type)) {
            return clothes.get(type);
        }

        return new ArrayList<>();
    }

    /**
     * Returns the total number of clothes.
     *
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
     * Checks whether the closet is empty.
     *
     * @return whether the closet is empty
     */
    public boolean isEmpty() {
        if (clothes.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Formats all clothes grouped by category for display.
     */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        String newline = System.lineSeparator();

        sb.append(newline);
        sb.append("Total number of clothing items: \n")
                .append(this.getTotalClothing())
                .append(newline);

        for (HashMap.Entry<String, ArrayList<Clothing>> entry : clothes.entrySet()) {

            sb.append(newline);
            sb.append(" -> ").append(entry.getKey().toUpperCase());
            sb.append(" (").append(entry.getValue().size()).append(")");
            sb.append(newline);

            sb.append("────────────────────────────────────────")
                    .append(newline);

            int count = 1;

            for (Clothing item : entry.getValue()) {

                sb.append(" ")
                        .append(count++)
                        .append(". ")
                        .append(item.toString())
                        .append(newline);
            }
        }

        return sb.toString();
    }

    // Functionality to help the user store their wardrobe

    private static Path getUsersFile(String username) {

        String name = username.trim();

        if (name.isEmpty() || name.length() > 30) {
            throw new IllegalArgumentException("Invalid username.");
        }

        for (char c : name.toCharArray()) {

            // https://www.geeksforgeeks.org/java/character-isletterordigit-in-java-with-examples/ <- documentation
            if (!Character.isLetterOrDigit(c) && c != '_' && c != '-') {
                throw new IllegalArgumentException(
                        "Username must contain only letters, numbers, _ or -."
                );
            }

        }

        return Path.of("data", "wardrobes", username.trim() + ".txt");
    }

    public void saveForUser(String username) throws IOException {

        Path file = getUsersFile(username);

        // make the directory if it doesn't exist
        Files.createDirectories(file.getParent());

        StringBuilder sb = new StringBuilder();

        // header of the file (includes activity level so saved items round-trip cleanly)
        sb.append("# category|subtype|fabric|weight|color|vibe|activity\n");

        // Go through every category in the HashMap
        for (ArrayList<Clothing> category : clothes.values()) {

            for (Clothing item : category) {

                sb.append(item.getType()).append("|")
                        .append(item.getSubtype().toUpperCase()).append("|")
                        .append(item.getFabric()).append("|")
                        .append(item.getWeight()).append("|")
                        .append(item.getColor()).append("|")
                        .append(item.getVibe()).append("|")
                        .append(item.getActivityLevel())
                        .append("\n");
            }
        }

        // write everything
        // https://www.geeksforgeeks.org/java/java-program-to-read-a-large-text-file-line-by-line/
        Files.writeString(file, sb.toString(), StandardCharsets.UTF_8);
    }

    public static Wardrobe loadForUser(String username) throws IOException {

        Path file = getUsersFile(username);

        Wardrobe wardrobe = new Wardrobe();

        // return empty wardrobe if one doesn't exist
        if (!Files.exists(file)) {
            return wardrobe;
        }

        List<String> lines = Files.readAllLines(
                file, StandardCharsets.UTF_8
        );

        HashMap<String, ArrayList<Clothing>> loadedClothes =
                new HashMap<>();

        for (int i = 0; i < lines.size(); i++) {

            String line = lines.get(i);

            if (line.isBlank() || line.startsWith("#")) {
                continue;
            }

            String[] fields = line.split("\\|", -1);

            // Accept both 6-field older files and 7-field files with activity level
            if (fields.length < 6 || fields.length > 7) {
                throw new IOException(
                        "Invalid wardrobe data on line " + (i + 1)
                );
            }

            try {

                Clothing item = createClothing(fields);

                loadedClothes
                        .computeIfAbsent(item.getType(), k -> new ArrayList<>())
                        .add(item);

            } catch (IllegalArgumentException e) {

                throw new IOException(
                        "Invalid clothing data on line " + (i + 1), e
                );
            }
        }

        wardrobe.clothes.putAll(loadedClothes);

        return wardrobe;
    }

    public static void main(String[] args) {
        Outerwear outer1 = new Outerwear(OuterwearType.JACKET, Fabric.DENIM, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.FORMAL, ActivityLevel.MEDIUM);
        Pants pants1 = new Pants(PantsType.JEANS, Fabric.LINEN, Weight.LIGHTWEIGHT, Color.BROWN, Vibe.FORMAL, ActivityLevel.HIGH);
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