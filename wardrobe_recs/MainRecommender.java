package wardrobe_recs;

import clothing.general.ActivityLevel;
import clothing.general.Clothing;
import clothing.general.ClothingType;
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
import clothing.shoes.Shoes;
import clothing.shoes.ShoeType;
import clothing.socks.Socks;
import clothing.socks.SocksType;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The MainRecommender class serves as the user interface for the Wardrobe Recommender 
 * application. This allows users to manage their personal wardrobes, including 
 * adding, viewing, and removing clothing items. It also coordinates the generation of 
 * outfit recommendations based on historical weather data, user-selected stype
 * preferences, and activity levels. Additionally, the application supports saving and 
 * loading individual user wardrobes. 
 * 
 * This class interacts with the Wardrobe, Recommender, WeatherLoader, Outfit, and SavedOutfits 
 * classes.
 * 
 * @Author Maddie + edits from Ellie
 */
public class MainRecommender {

    private static Wardrobe wardrobe = new Wardrobe();
    private static Scanner newScan = new Scanner(System.in);
    private static Recommender recommender = new Recommender();
    private static String currUser;
    private static SavedOutfits savedOutfits;

    private static final String WEATHER_PATH = "data/processed/claremont_weather_data.txt";

    /**
     * Helper function for adding types using enumeration classes. Displays the available 
     * constants of an enumeration and allows the user to select one through console input.
     * 
     * @param <E>
     * @param scan
     * @param enumClass
     * @param prompt
     * @return
     */
    private static <E extends Enum<E>> E pickEnum(Scanner scan, Class<E> enumClass, String prompt) {

        E[] options = enumClass.getEnumConstants(); // from the Class documentation

        // Prints out the options for a particular clothing type
        while (true) {

            System.out.println(prompt);

            for (int k = 0; k < options.length; k++) {
                System.out.println((k + 1) + ": " + options[k]);
            }

            System.out.println("------------------------------------------------------------");
            System.out.print("Enter a number: ");
            int choice = scan.nextInt();
            System.out.println("------------------------------------------------------------");

            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }

            System.out.println("Invalid selection, please try again and enter a valid number");
            System.out.println("------------------------------------------------------------");
        }
    }

    /**
     * Creates a clothing object based on the specified clothing category. Prompts the user to 
     * select a specific clothing subtype and its shared attributes, including fabric, weight, 
     * color, vibe, and activity level.
     * 
     * @param type the general category of clothing to create
     * @return a Clothing object containing the selected attributes
     */
    public static Clothing enumProtocol(ClothingType type) {

        Clothing clothing;

        // Determine the specific clothing subtype
        switch (type) {

            case OUTERWEAR -> {
                OuterwearType newType = pickEnum(newScan, OuterwearType.class, "Pick an outerwear type:");
                clothing = new Outerwear(newType, null, null, null, null, null);
            }

            case PANTS -> {
                PantsType newType = pickEnum(newScan, PantsType.class, "Pick a pants type:");
                clothing = new Pants(newType, null, null, null, null, null);
            }

            case SHIRT -> {
                ShirtType newType = pickEnum(newScan, ShirtType.class, "Pick a shirt type:");
                clothing = new Shirt(newType, null, null, null, null, null);
            }

            case SHOES -> {
                ShoeType newType = pickEnum(newScan, ShoeType.class, "Pick a shoe type:");
                clothing = new Shoes(newType, null, null, null, null, null);
            }

            case SOCKS -> {
                SocksType newType = pickEnum(newScan, SocksType.class, "Pick a sock type:");
                clothing = new Socks(newType, null, null, null, null, null);
            }

            default -> throw new IllegalArgumentException("Unknown clothing type: " + type);
        }

        // Collect the shared attributes
        Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
        Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
        Color color = pickEnum(newScan, Color.class, "Pick a color:");
        Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
        ActivityLevel level = pickEnum(newScan, ActivityLevel.class, "Pick an Activity Level:");

        // Return the completed object
        clothing.setFabric(fabric);
        clothing.setWeight(weight);
        clothing.setColor(color);
        clothing.setVibe(vibe);
        clothing.setActivityLevel(level);

        return clothing;
    }

    /**
     * Function to pick an action in the recommender and execute the action
     * 
     * @param num
     * @param start
     */
    public static void pick() {

        boolean start = true;

        while (start) {

            // https://stackoverflow.com/questions/28356801/triple-quotes-in-java-like-scala
            System.out.println("""
            ------------------------------------------------------------
            Pick Between:
              0: Exit
              1: Add Outerwear
              2: Add Pants
              3: Add Shirts
              4: Add Shoes
              5: Add Socks
              6: Show Wardrobe
              7: Remove Item
              8: Make Outfit Recommendation
              9: View Saved Outfits
            """);

            try {

                System.out.println("------------------------------------------------------------");
                System.out.print("Enter a number: ");
                int i = newScan.nextInt();
                System.out.println("------------------------------------------------------------");

                // uses a switch to pick cases
                switch (i) {

                    case 0 -> {
                        saveCurrentWardrobe();
                        start = false;
                    }

                    case 1 -> {
                        wardrobe.addClothing(enumProtocol(ClothingType.OUTERWEAR));
                        saveCurrentWardrobe();
                    }

                    case 2 -> {
                        wardrobe.addClothing(enumProtocol(ClothingType.PANTS));
                        saveCurrentWardrobe();
                    }

                    case 3 -> {
                        wardrobe.addClothing(enumProtocol(ClothingType.SHIRT));
                        saveCurrentWardrobe();
                    }

                    case 4 -> {
                        wardrobe.addClothing(enumProtocol(ClothingType.SHOES));
                        saveCurrentWardrobe();
                    }

                    case 5 -> {
                        wardrobe.addClothing(enumProtocol(ClothingType.SOCKS));
                        saveCurrentWardrobe();
                    }

                    case 6 -> {
                        if (wardrobe.getTotalClothing() == 0) {
                            System.out.println("Wardrobe Empty!! Add clothes to receive recommendations!");
                        } else {
                            System.out.println(wardrobe.toString());
                        }
                    }

                    case 7 -> {
                        newScan.nextLine();
                        System.out.println("What type of clothing would you like to remove?");
                        System.out.println("------------------------------------------------------------");
                        System.out.println("Enter Outerwear, Pants, Shirt, Shoe, or Sock:");
                        String enteredType = newScan.nextLine().trim();
                        String type = normalizeClothingType(enteredType);
                         System.out.println("------------------------------------------------------------");

                        if (type == null) {
                            System.out.println("Invalid selection, please try again and enter a clothing type");
                            break;
                        }

                        ArrayList<Clothing> clothingList = wardrobe.getClothing(type);

                        if (clothingList.isEmpty()) {
                            System.out.println("No clothing of that type found!");
                        } 
                        else {
                            System.out.println("Select the clothing item you want to remove:");

                            for (int k = 0; k < clothingList.size(); k++) {
                                System.out.println((k + 1) + ". " + clothingList.get(k));
                            }

                            System.out.println("------------------------------------------------------------");
                            int choice = newScan.nextInt();
                            newScan.nextLine();
                            System.out.println("------------------------------------------------------------");

                            if (choice >= 1 && choice <= clothingList.size()) {
                                Clothing clothing = clothingList.get(choice - 1);
                                wardrobe.removeClothing(clothing);

                                System.out.println("Clothing successfully removed!");
                            } else {
                                System.out.println("Invalid selection, please try again and enter a valid number");
                            }
                        }

                        saveCurrentWardrobe();
                    }

                    case 8 -> {

                        String weatherPath = WEATHER_PATH;
                        System.out.println("Weather data is available  November 22nd, 2023 through November 20th, 2026");
                        WeatherLoader wl = new WeatherLoader(weatherPath);
                        System.out.println();

                        System.out.println("Please enter a date");
                        System.out.print("  Year: ");
                        int year = newScan.nextInt();

                        System.out.print("  Month (as an integer): ");
                        int mo = newScan.nextInt();

                        System.out.print("  Day: ");
                        int day = newScan.nextInt();
                        System.out.println(); 

                        LocalDate date;

                        try {
                            date = LocalDate.of(year, mo, day);
                        } 
                        catch (DateTimeException e) {
                            System.out.println("Invalid selection, please try again and enter a valid number");
                            break;
                        }

                        System.out.println("------------------------------------------------------------");
                        Vibe v = pickEnum(newScan, Vibe.class, "What is the vibe?");
                        ActivityLevel a = pickEnum(newScan, ActivityLevel.class, "How active will you be today?");

                        Outfit recommended = recommender.makeRecommendation(date, wl, v, a, wardrobe);

                        if (recommended == null) {
                            System.out.println("Could not generate an outfit. Either no weather data is available for "
                                 + date + " or your wardrobe is missing one or more required clothing categories.");
                            break;
                        }

                        System.out.println("Your Outfit:");
                        System.out.println(recommended);
                        System.out.println("\nWould you like to save this outfit? \n 1: YES \n 2: NO");
                        System.out.println("------------------------------------------------------------");
                        System.out.print("Enter a number: ");
                        int saved = newScan.nextInt();
                        System.out.println("------------------------------------------------------------");

                        if (saved == 1) {
                            savedOutfits.add(date, recommended);
                            System.out.println("Outfit successfully saved!");
                        } 
                        else {
                            System.out.println("Outfit was not saved.");
                        }
                    }

                    case 9 -> {
                        if (savedOutfits.isEmpty()) {
                            System.out.println("No saved outfits! Ask for a recommendation and a date to get outfits to save!");
                        } else {
                            System.out.println(savedOutfits.toString());
                        }
                    }

                    /* Code used for testing but wanted to show off that I used it
                    case 10 -> {
                        populateWardrobe();
                    }
                    */

                    default -> {
                        System.out.println("\nInvalid selection, please try again and enter a valid number");
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid selection, please try again and enter a valid number");
                newScan.nextLine();
            }
        }
    }

    /**
     * Converts a clothing category entered by the user into a standardized category name
     * recognized by the Wardrobe class.
     * 
     * @param enteredType the clothing category entered by the user
     * @return the standardized clothing category name, or null if other
     */
    private static String normalizeClothingType(String enteredType) {
        return switch (enteredType.toLowerCase()) {
            case "outerwear" -> "Outerwear";
            case "pants" -> "Pants";
            case "shirt", "shirts" -> "Shirt";
            case "shoe", "shoes" -> "Shoe";
            case "sock", "socks" -> "Sock";
            default -> null;
        };
    }

    // I'm lazy so here is some automatic clothing adders
    // This was for testing and no longer exists 
    public static void populateWardrobe() {

        // Outerwear
        Outerwear jacket = new Outerwear(
            OuterwearType.JACKET,
            Fabric.COTTON,
            Weight.MIDWEIGHT,
            Color.BLACK,
            Vibe.CASUAL,
            ActivityLevel.LOW
        );

        Outerwear hoodie = new Outerwear(
            OuterwearType.JACKET,
            Fabric.COTTON,
            Weight.HEAVYWEIGHT,
            Color.WHITE,
            Vibe.STREETWEAR,
            ActivityLevel.MEDIUM
        );

        // Pants
        Pants jeans = new Pants(
            PantsType.JEANS,
            Fabric.DENIM,
            Weight.MIDWEIGHT,
            Color.BLUE,
            Vibe.CASUAL,
            ActivityLevel.LOW
        );

        Pants trousers = new Pants(
            PantsType.JEANS,
            Fabric.COTTON,
            Weight.MIDWEIGHT,
            Color.BLACK,
            Vibe.FORMAL,
            ActivityLevel.LOW
        );

        // Shirts
        Shirt tShirt = new Shirt(
            ShirtType.TSHIRT,
            Fabric.COTTON,
            Weight.LIGHTWEIGHT,
            Color.WHITE,
            Vibe.CASUAL,
            ActivityLevel.HIGH
        );

        Shirt formalShirt = new Shirt(
            ShirtType.BUTTON_UP,
            Fabric.COTTON,
            Weight.LIGHTWEIGHT,
            Color.WHITE,
            Vibe.FORMAL,
            ActivityLevel.LOW
        );

        // Shoes
        Shoes sneakers = new Shoes(
            ShoeType.SNEAKERS,
            Fabric.LEATHER,
            Weight.MIDWEIGHT,
            Color.WHITE,
            Vibe.CASUAL,
            ActivityLevel.HIGH
        );

        // Socks
        Socks socks = new Socks(
            SocksType.CREW,
            Fabric.COTTON,
            Weight.LIGHTWEIGHT,
            Color.BLACK,
            Vibe.CASUAL,
            ActivityLevel.MEDIUM
        );

        // Add everything to the wardrobe
        wardrobe.addClothing(jacket);
        wardrobe.addClothing(hoodie);
        wardrobe.addClothing(jeans);
        wardrobe.addClothing(trousers);
        wardrobe.addClothing(tShirt);
        wardrobe.addClothing(formalShirt);
        wardrobe.addClothing(sneakers);
        wardrobe.addClothing(socks);

        saveCurrentWardrobe();

        System.out.println("Wardrobe successfully populated! Yay!");
    }

    /**
     * Saves the current user's wardrobe to storage and displays a confirmation message.
     */
    private static void saveCurrentWardrobe() {

        try {
            wardrobe.saveForUser(currUser);
            System.out.println("Wardrobe successfully saved!");
        } catch (IOException e) {
            System.out.println(
                "Error saving wardrobe: " + e.getMessage()
            );
        }
    }

    /**
     * Starts the application. Prompts the user for a username, initializes their saved 
     * outfits, and attempts to load their previously saved wardrobe. If loading succeeds, 
     * displays the user's wardrobe information and launches the main menu.
     * 
     * @param args
     */
    public static void main(String[] args) {

        System.out.println("Welcome to the Wardrobe Recommender!");
        System.out.print("Enter your username: ");
        currUser = newScan.nextLine().trim();

        savedOutfits = new SavedOutfits(currUser);

        try {
            wardrobe = Wardrobe.loadForUser(currUser);

            System.out.println(
                "\nWelcome, " + currUser + "!"
            );

            System.out.println(
                "Your wardrobe currently contains "
                + wardrobe.getTotalClothing() + " items."
            );

            pick();
        } catch (IOException | IllegalArgumentException e) {
            System.out.println(
                "Could not load your wardrobe: " + e.getMessage()
            );
        }
    }
}
