package wardrobe_recs;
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
import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.LocalDate;


public class MainRecommender {
    
    private static Wardrobe wardrobe = new Wardrobe();
    private static Scanner newScan = new Scanner(System.in);
    private static Recommender recommender = new Recommender();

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
            System.out.println("------------------------------------------------------------");

            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }

            System.out.println("Invalid choice, try again.");

        }

    }

    /**
     * Function to pick an action in the recommender and execute the action
     * 
     * @param num
     * @param start
     */
    public static void pick(){
        
        boolean start = true;

        if (start){
            System.out.println("Pick Between: \n 0: Exit \n 1: Add Outerwear \n 2: Add Pants\n 3: Add Shirts \n 4: Add Shoes \n 5: Add Socks \n 6: Show Wardrobe \n 7: Make Outfit Recommendation");
            
            try {
                
                System.out.println("------------------------------------------------------------");
                System.out.print("Enter a number: ");
                int i = newScan.nextInt();
                System.out.println("------------------------------------------------------------");

            // Uses a switch to pick cases
            switch (i) {

                case 0 -> {
                    start = false;
                }

                case 1 -> {
                    OuterwearType type = pickEnum(newScan, OuterwearType.class, "Pick a type:");
                    Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
                    Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
                    Color color = pickEnum(newScan, Color.class, "Pick a color:");
                    Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
                    wardrobe.addClothing(new Outerwear(type, fabric, weight, color, vibe));
                }

                case 2 -> {
                    PantsType type = pickEnum(newScan, PantsType.class, "Pick a type:");
                    Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
                    Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
                    Color color = pickEnum(newScan, Color.class, "Pick a color:");
                    Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
                    wardrobe.addClothing(new Pants(type, fabric, weight, color, vibe));
                }
                case 3 -> {
                    ShirtType type = pickEnum(newScan, ShirtType.class, "Pick a type:");
                    Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
                    Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
                    Color color = pickEnum(newScan, Color.class, "Pick a color:");
                    Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
                    wardrobe.addClothing(new Shirt(type, fabric, weight, color, vibe));
                }
                case 4 -> {
                    ShoeType type = pickEnum(newScan, ShoeType.class, "Pick a type:");
                    Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
                    Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
                    Color color = pickEnum(newScan, Color.class, "Pick a color:");
                    Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
                    wardrobe.addClothing(new Shoes(type, fabric, weight, color, vibe));
                }
                case 5 -> {
                    SocksType type = pickEnum(newScan, SocksType.class, "Pick a type:");
                    Fabric fabric = pickEnum(newScan, Fabric.class, "Pick a fabric:");
                    Weight weight = pickEnum(newScan, Weight.class, "Pick a weight:");
                    Color color = pickEnum(newScan, Color.class, "Pick a color:");
                    Vibe vibe = pickEnum(newScan, Vibe.class, "Pick a vibe:");
                    wardrobe.addClothing(new Socks(type, fabric, weight, color, vibe));
                }

                case 6 -> {
                    wardrobe.toString(); 
                }

                case 7 -> {
                    System.out.println("What is the date today? First Year:");
                    int year = newScan.nextInt();
                    System.out.println("Next the month (as an integer):");
                    int mo = newScan.nextInt();
                    System.out.println("And the day:");
                    int day = newScan.nextInt();

                    LocalDate date = LocalDate.of(year, mo, day);
                    
                    System.out.println("What is the vibe?: \n 1: Casual \n 2: Formal \n 3: Sporty \n 4: Business \n 5: Streetwear");
                    int vibe = newScan.nextInt();
                    Vibe v;

                    switch (vibe) {
                        case 1 -> v = Vibe.CASUAL;
                        case 2 -> v = Vibe.FORMAL;
                        case 3 -> v = Vibe.SPORTY;
                        case 4 -> v = Vibe.BUSINESS;
                        case 5 -> v = Vibe.STREETWEAR;
                        default -> v = Vibe.CASUAL; // arbitrary default
                    }

                    WeatherLoader wl = new WeatherLoader("defualt path");

                    recommender.makeRecommendation(date, wl, v, wardrobe);
                }

                default -> {
                    System.out.println("Invalid Choice! Try again.");
                }

            }
            }
            catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
                newScan.nextLine();   

            }
        }
    }

    public static void main(String[] args){
        
        /* 
            Draft: 

            System.out.println("Choose from: \n 1: Manual Addition \n 2: Import from text file, write each item as");
            int x = newScan.nextInt();

            if (x == 2) {
                bool1 = false;
            }
        
        */

        // Running for tests
        pick();
    }

}