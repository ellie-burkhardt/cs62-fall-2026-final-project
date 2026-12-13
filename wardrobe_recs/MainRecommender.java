package wardrobe_recs;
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

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDate;
import clothing.general.ActivityLevel;
import java.util.ArrayList;


public class MainRecommender {
    
    private static Wardrobe wardrobe = new Wardrobe();
    private static Scanner newScan = new Scanner(System.in);
    private static Recommender recommender = new Recommender();
    private static String currUser;
    private static SavedOutfits savedOutfits = new SavedOutfits();

     /**
     * Helper function for adding types using enumeration classes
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
            System.out.println("\n------------------------------------------------------------");

            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }

            System.out.println("Invalid choice, try again.");

        }

    }

    public static Clothing enumProtocol(ClothingType type) {

        Clothing clothing;

        // Determine the specific clothing subtype
        switch (type) {

            case OUTERWEAR -> {
                OuterwearType newType = pickEnum(newScan, OuterwearType.class, "Pick an outerwear type:");
                clothing = new Outerwear(newType, null, null, null, null,null);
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
    public static void pick(){
        
        boolean start = true;

        while (start){
            
            //System.out.println("Pick Between: \n 0: Exit \n 1: Add Outerwear \n 2: Add Pants\n 3: Add Shirts \n 4: Add Shoes \n 5: Add Socks \n 6: Show Wardrobe \n 7: Make Outfit Recommendation");
            System.out.println("""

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
              9: Automatically Populate Wardrobe

            """);

            try {
                
                System.out.println("------------------------------------------------------------");
                System.out.print("Enter a number: ");
                int i = newScan.nextInt();
                System.out.println("\n------------------------------------------------------------");

            // Uses a switch to pick cases
            switch (i) {

                case 0 -> {
                    start = false;
                    saveCurrentWardrobe();
                    break;
                }

                case 1 -> {
                    wardrobe.addClothing(enumProtocol(ClothingType.OUTERWEAR));
                    saveCurrentWardrobe();
                    break;
                }

                case 2 -> {
                    wardrobe.addClothing(enumProtocol(ClothingType.PANTS));
                    saveCurrentWardrobe();
                    break;
                }

                case 3 -> {
                    wardrobe.addClothing(enumProtocol(ClothingType.SHIRT));
                    saveCurrentWardrobe();
                    break;
                }

                case 4 -> {
                    wardrobe.addClothing(enumProtocol(ClothingType.SHOES));
                    saveCurrentWardrobe();
                    break;
                }

                case 5 -> {
                    wardrobe.addClothing(enumProtocol(ClothingType.SOCKS));
                    saveCurrentWardrobe();
                    break;
                }

                case 6 -> {
                    if (wardrobe.isEmpty()) {
                        System.out.println("Wardrobe Empty!! Add clothes to recieve recommendations!");
                    }
                    else {
                        wardrobe.toString(); 
                    }
                    break;
                }

                case 7 -> {
                    System.out.println("What type of clothing would you like to remove?");
                    String type = newScan.nextLine();

                    ArrayList<Clothing> clothingList = wardrobe.getClothing(type);

                    if (clothingList.isEmpty()) {
                        System.out.println("No clothing of that type found!");
                    } else {
                        System.out.println("Select the clothing item you want to remove:");

                        for (int k = 0; k < clothingList.size(); k++) {
                            System.out.println((k + 1) + ". " + clothingList.get(k));
                        }

                        int choice = newScan.nextInt();
                        newScan.nextLine();

                        if (choice >= 1 && choice <= clothingList.size()) {
                            Clothing clothing = clothingList.get(choice - 1);
                            wardrobe.removeClothing(clothing);

                            System.out.println("Clothing successfully removed!");
                        } 
                        else {
                            System.out.println("Invalid selection!");
                        }
                    }

                    saveCurrentWardrobe();
                    break;
                }

                case 8 -> {

                    System.out.println("Please enter a date");
                    System.out.print("Year: ");
                    int year = newScan.nextInt();

                    System.out.print("Month (as an integer): ");
                    int mo = newScan.nextInt();

                    System.out.print("Day: ");
                    int day = newScan.nextInt();

                    LocalDate date = LocalDate.of(year, mo, day);

                    System.out.println("\nWhat is the vibe?: \n 1: Casual \n 2: Formal \n 3: Sporty \n 4: Business \n 5: Streetwear");
                    
                    System.out.println("\n------------------------------------------------------------");
                    System.out.print("Enter a number: ");
                    int vibe = newScan.nextInt();
                    System.out.println("------------------------------------------------------------");

                    Vibe v;

                    switch (vibe) {
                        case 1 -> v = Vibe.CASUAL;
                        case 2 -> v = Vibe.FORMAL;
                        case 3 -> v = Vibe.SPORTY;
                        case 4 -> v = Vibe.BUSINESS;
                        case 5 -> v = Vibe.STREETWEAR;
                        default -> v = Vibe.CASUAL;
                    }

                    //String weatherPath = "/Users/ellie/Documents/cs62/cs62-fall-2026-final-project/data/processed/claremont_weather_data.txt";

                    String weatherPath = "data/processed/claremont_weather_data.txt";
                    WeatherLoader wl = new WeatherLoader(weatherPath);



                    Outfit fit = recommender.makeRecommendation(date, wl, v, wardrobe);

                    try{
                        System.out.println(fit.toString());
                    }
                    catch (NullPointerException e){
                        System.out.print("One of two issues has occured. Either " + date + " is an invalid date."
                        + "\n Or, there are not enough items to populate the wardrobe. Please check both.");
                    }
                    
                    break;
                }

                case 9 -> {
                    populateWardrobe();
                    System.out.println("How active will you be today?: \n 1: Low \n 2: Medium \n 3: High");
                    int activity = newScan.nextInt();
                    ActivityLevel a;

                    switch (activity) {
                        case 1 -> a = ActivityLevel.LOW;
                        case 2 -> a = ActivityLevel.MEDIUM;
                        case 3 -> a = ActivityLevel.HIGH;
                        default -> a = ActivityLevel.LOW;
                    }


                    WeatherLoader wl = new WeatherLoader("defualt path");

                    Outfit recommended = recommender.makeRecommendation(date, wl, v, a, wardrobe);
                    System.out.println("Your recommended outfit!: \n Outerwear:" + recommended.getOuter() + "\n Shirt:" + recommended.getShirt() + "\n Pants:" + recommended.getPants() + "\n Socks:" + recommended.getSocks() + "\n Shoes:" + recommended.getShoes());
                    System.out.println("Would you like to save this outfit? \n 1: Yes \n 2: No");

                    int saved = newScan.nextInt();

                    if (saved == 1) {
                        savedOutfits.add(recommended);
                    }

                    System.out.println("Successfully saved!");
                    break;
                }

                case 8 -> {
                    if (savedOutfits.isEmpty()) {
                        System.out.println("No saved outfits! Ask for a recommendation and a date to get outfits to save!");
                    } 
                    else {
                        System.out.println(savedOutfits.toString());
                    }
        
                   break;

                }

                default -> {
                    System.out.println("Invalid Choice! Try again.\n");
                    System.out.println("Invalid Choice! Try again.");
                    break;
                }

            }
            }
            catch (InputMismatchException e) {
                System.out.println("\nPlease enter a number:\n");
                newScan.nextLine();   

            }
        }
    }

    // I'm lazy so here is some automatic clothing adders
    public static void populateWardrobe() {

        // Outerwear
        Outerwear jacket = new Outerwear(
            OuterwearType.JACKET, 
            Fabric.COTTON, 
            Weight.MIDWEIGHT, 
            Color.BLACK, 
            Vibe.CASUAL
        );

        Outerwear hoodie = new Outerwear(
            OuterwearType.JACKET, 
            Fabric.COTTON, 
            Weight.HEAVYWEIGHT, 
            Color.WHITE, 
            Vibe.STREETWEAR
        );

        // Pants
        Pants jeans = new Pants(
            PantsType.JEANS, 
            Fabric.DENIM, 
            Weight.MIDWEIGHT, 
            Color.BLUE, 
            Vibe.CASUAL
        );

        Pants trousers = new Pants(
            PantsType.JEANS, 
            Fabric.COTTON, 
            Weight.MIDWEIGHT, 
            Color.BLACK, 
            Vibe.FORMAL
        );

        // Shirts
        Shirt tShirt = new Shirt(
            ShirtType.TSHIRT, 
            Fabric.COTTON, 
            Weight.LIGHTWEIGHT, 
            Color.WHITE, 
            Vibe.CASUAL
        );

        Shirt formalShirt = new Shirt(
            ShirtType.BUTTON_UP, 
            Fabric.COTTON, 
            Weight.LIGHTWEIGHT, 
            Color.WHITE, 
            Vibe.FORMAL
        );

        // Shoes
        Shoes sneakers = new Shoes(
            ShoeType.SNEAKERS, 
            Fabric.LEATHER, 
            Weight.MIDWEIGHT, 
            Color.WHITE, 
            Vibe.CASUAL
        );

        // Socks
        Socks socks = new Socks(
            SocksType.CREW, 
            Fabric.COTTON, 
            Weight.LIGHTWEIGHT, 
            Color.BLACK, 
            Vibe.CASUAL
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

        System.out.println("Wardrobe successfully populated!");
    }

    private static void saveCurrentWardrobe() {

        try {

            wardrobe.saveForUser(currUser);

            System.out.println("Wardrobe successfully saved!");

        }
        catch (IOException e) {

            System.out.println(
                "Error saving wardrobe: " + e.getMessage()
            );
        }

    public static void main(String[] args){

        System.out.println("Welcome to the Wardrobe Recommender!");

        System.out.print("Enter your username: ");

        currUser = newScan.nextLine().trim();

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

        }
        catch (IOException | IllegalArgumentException e) {

            System.out.println(
                "Could not load your wardrobe: " + e.getMessage()
            );
        }

    }
}