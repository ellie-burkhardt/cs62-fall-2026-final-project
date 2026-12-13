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
import java.util.Scanner;

// Terminal-based UI for managing a wardrobe, getting weather-based outfit picks, and viewing saved outfits
public class MainRecommender {

    private static Wardrobe wardrobe = new Wardrobe();
    private static Scanner newScan = new Scanner(System.in);
    private static Recommender recommender = new Recommender();
    private static String currUser;
    private static SavedOutfits savedOutfits = new SavedOutfits();

    private static final String WEATHER_PATH = "data/processed/claremont_weather_data.txt";

    // Reads an integer safely so typing letters never crashes a menu or enum prompt
    private static int readInt(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scan.hasNextInt()) {
                int value = scan.nextInt();
                scan.nextLine(); // clear leftover newline
                return value;
            }
            System.out.println("Please enter a valid number.");
            scan.nextLine(); // discard invalid input
        }
    }

    /**
     * Helper function for adding types using enumeration classes.
     *
     * @param <E> enum type
     * @param scan scanner reading console input
     * @param enumClass enum class to display choices from
     * @param prompt question shown above the numbered list
     * @return chosen enum constant
     */
    private static <E extends Enum<E>> E pickEnum(Scanner scan, Class<E> enumClass, String prompt) {
        E[] options = enumClass.getEnumConstants();

        while (true) {
            System.out.println("\n" + prompt);
            System.out.println("--------------------------------------------------");
            for (int k = 0; k < options.length; k++) {
                System.out.printf("  %d) %s%n", k + 1, options[k]);
            }
            System.out.println("--------------------------------------------------");

            int choice = readInt(scan, "Enter a number: ");

            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }

            System.out.println("Invalid choice, try again.");
        }
    }

    public static Clothing enumProtocol(ClothingType type) {
        Clothing clothing;

        // Pick the specific subtype for whichever clothing category the user chose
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

        // Collect shared attributes so scoring has full context
        Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
        Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
        Color color = pickEnum(newScan, Color.class, "Pick a color:");
        Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
        ActivityLevel level = pickEnum(newScan, ActivityLevel.class, "Pick an activity level:");

        clothing.setFabric(fabric);
        clothing.setWeight(weight);
        clothing.setColor(color);
        clothing.setVibe(vibe);
        clothing.setActivityLevel(level);

        return clothing;
    }

    
    private static void printMainMenu() {
        System.out.println("""

        ==================================================
        WARDROBE RECOMMENDER
        ==================================================
        [Add Clothing]
            1) Outerwear      2) Pants         3) Shirt
            4) Shoes          5) Socks

        [Your Wardrobe & Outfits]
            6) View Wardrobe               7) Remove Item
            9) View Saved Outfits          10) Load Starter Wardrobe

        [Recommendations]
            8) Get Outfit Recommendation

            0) Save & Exit
        --------------------------------------------------""");
            }

    private static void printOutfitCard(Outfit outfit, WeatherData wd, Vibe v, ActivityLevel a) {
        System.out.println("\n--------------------------------------------------");
        System.out.printf("  OUTFIT FOR %s (High: %.1f°F / Low: %.1f°F | Wind: %.1f mph | Rain: %.1f mm)%n",
                wd.getDate(), wd.getHighF(), wd.getLowF(), wd.getWindMph(), wd.getPrecipitationMm());
        System.out.printf("  Vibe: %s  |  Activity: %s%n", v, a);
        System.out.println("--------------------------------------------------");
        System.out.println("  Outerwear : " + outfit.getOuter());
        System.out.println("  Top       : " + outfit.getShirt());
        System.out.println("  Bottoms   : " + outfit.getPants());
        System.out.println("  Shoes     : " + outfit.getShoes());
        System.out.println("  Socks     : " + outfit.getSocks());
        System.out.println("--------------------------------------------------");
    }

    /**
     * Runs the main interactive menu loop until the user chooses to exit.
     */
    public static void pick() {
        boolean start = true;

        while (start) {
            printMainMenu();
            int i = readInt(newScan, "Choose an option: ");

            switch (i) {
                case 0 -> {
                    saveCurrentWardrobe();
                    System.out.println("Goodbye! See you next time.");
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
                        System.out.println("Your wardrobe is empty. Add clothes or load starter items first!");
                    } else {
                        System.out.println("\n=== Wardrobe for " + currUser + " ===");
                        System.out.println(wardrobe.toString());
                    }
                }

                case 7 -> {
                    System.out.println("What type of clothing would you like to remove?");
                    System.out.print("Enter Outerwear, Pants, Shirt, Shoe, or Sock: ");
                    String enteredType = newScan.nextLine().trim();
                    String type = normalizeClothingType(enteredType);

                    if (type == null) {
                        System.out.println("Invalid clothing category.");
                        break;
                    }

                    ArrayList<Clothing> clothingList = wardrobe.getClothing(type);

                    if (clothingList.isEmpty()) {
                        System.out.println("No clothing of that type found.");
                    } else {
                        System.out.println("\nSelect the clothing item you want to remove:");
                        for (int k = 0; k < clothingList.size(); k++) {
                            System.out.printf("  %d) %s%n", k + 1, clothingList.get(k));
                        }

                        int choice = readInt(newScan, "Enter item number: ");

                        if (choice >= 1 && choice <= clothingList.size()) {
                            Clothing clothing = clothingList.get(choice - 1);
                            wardrobe.removeClothing(clothing);
                            System.out.println("Clothing item removed.");
                        } else {
                            System.out.println("Invalid selection.");
                        }
                    }

                    saveCurrentWardrobe();
                }

                case 8 -> {
                    System.out.println("\nEnter a date for your outfit recommendation:");
                    int year = readInt(newScan, "  Year (e.g. 2024): ");
                    int mo = readInt(newScan, "  Month (1-12): ");
                    int day = readInt(newScan, "  Day (1-31): ");

                    LocalDate date;
                    try {
                        date = LocalDate.of(year, mo, day);
                    } catch (DateTimeException e) {
                        System.out.println("That is not a valid calendar date. Please try again.");
                        break;
                    }

                    Vibe v = pickEnum(newScan, Vibe.class, "What is the vibe?");
                    ActivityLevel a = pickEnum(newScan, ActivityLevel.class, "How active will you be today?");

                    WeatherLoader wl = new WeatherLoader(WEATHER_PATH);
                    WeatherData wd = wl.getData(date);
                    Outfit recommended = recommender.makeRecommendation(date, wl, v, a, wardrobe);

                    if (recommended == null || wd == null) {
                        System.out.println("Could not generate an outfit. Either no weather data is available for "
                                + date + " or your wardrobe is missing one or more required clothing categories.");
                        break;
                    }

                    printOutfitCard(recommended, wd, v, a);
                    System.out.println("Save this outfit for your session?");
                    System.out.println("  1) Yes");
                    System.out.println("  2) No");
                    int saved = readInt(newScan, "Enter a number: ");

                    if (saved == 1) {
                        savedOutfits.add(recommended);
                        System.out.println("Outfit saved for this session!");
                    } else {
                        System.out.println("Outfit was not saved.");
                    }
                }

                case 9 -> {
                    if (savedOutfits.isEmpty()) {
                        System.out.println("No saved outfits yet. Get a recommendation first to save one!");
                    } else {
                        System.out.println("\n" + savedOutfits.toString());
                    }
                }

                case 10 -> populateWardrobe();

                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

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

    // Starter items so it's easy to test recommendations right away
    public static void populateWardrobe() {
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

        Shoes sneakers = new Shoes(
                ShoeType.SNEAKERS,
                Fabric.LEATHER,
                Weight.MIDWEIGHT,
                Color.WHITE,
                Vibe.CASUAL,
                ActivityLevel.HIGH
        );

        Socks socks = new Socks(
                SocksType.CREW,
                Fabric.COTTON,
                Weight.LIGHTWEIGHT,
                Color.BLACK,
                Vibe.CASUAL,
                ActivityLevel.MEDIUM
        );

        wardrobe.addClothing(jacket);
        wardrobe.addClothing(hoodie);
        wardrobe.addClothing(jeans);
        wardrobe.addClothing(trousers);
        wardrobe.addClothing(tShirt);
        wardrobe.addClothing(formalShirt);
        wardrobe.addClothing(sneakers);
        wardrobe.addClothing(socks);

        saveCurrentWardrobe();
        System.out.println("Starter wardrobe loaded!");
    }

    private static void saveCurrentWardrobe() {
        try {
            wardrobe.saveForUser(currUser);
            System.out.println("Wardrobe saved.");
        } catch (IOException e) {
            System.out.println("Error saving wardrobe: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  Welcome to the Wardrobe Recommender!");
        System.out.println("==================================================");
        System.out.print("Enter your username: ");
        currUser = newScan.nextLine().trim();

        try {
            wardrobe = Wardrobe.loadForUser(currUser);
            System.out.println("\nWelcome back, " + currUser + "!");
            System.out.println("Current wardrobe count: " + wardrobe.getTotalClothing() + " item(s).");
            pick();
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Could not load your wardrobe: " + e.getMessage());
        }
    }
}