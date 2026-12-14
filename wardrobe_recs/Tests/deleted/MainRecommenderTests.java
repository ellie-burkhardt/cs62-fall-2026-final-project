package wardrobe_recs.Tests.deleted;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import clothing.general.*;
import clothing.outerwear.*;
import clothing.pants.*;
import clothing.shirts.*;
import clothing.shoes.*;
import clothing.socks.*;
import wardrobe_recs.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

// Basic tests for Wardrobe, SavedOutfits, and Recommender
public class MainRecommenderTests {

    @Test
    public void wardrobeAddRemoveAndQueryTest() {
        Wardrobe w = new Wardrobe();
        assertTrue(w.isEmpty());

        Shirt shirt = new Shirt(ShirtType.TSHIRT, Fabric.COTTON, Weight.LIGHTWEIGHT,
                Color.WHITE, Vibe.CASUAL, ActivityLevel.HIGH);
        Pants pants = new Pants(PantsType.JEANS, Fabric.DENIM, Weight.MIDWEIGHT,
                Color.BLUE, Vibe.CASUAL, ActivityLevel.LOW);

        w.addClothing(shirt);
        w.addClothing(pants);

        assertEquals(2, w.getTotalClothing());
        assertEquals(1, w.getClothing("Shirt").size());
        assertTrue(w.getClothing("Outerwear").isEmpty());

        w.removeClothing(shirt);
        assertEquals(1, w.getTotalClothing());
        assertTrue(w.getClothing("Shirt").isEmpty());
    }

    @Test
    public void wardrobeSaveAndLoadRoundTripTest() throws IOException {
        String testUser = "junit_temp_user";
        Path savedFile = Path.of("data", "wardrobes", testUser + ".txt");

        try {
            Wardrobe w = new Wardrobe();
            Shirt shirt = new Shirt(ShirtType.BUTTON_UP, Fabric.COTTON, Weight.LIGHTWEIGHT,
                    Color.BLUE, Vibe.FORMAL, ActivityLevel.LOW);
            w.addClothing(shirt);

            w.saveForUser(testUser);
            Wardrobe loaded = Wardrobe.loadForUser(testUser);

            assertEquals(1, loaded.getTotalClothing());
            Clothing loadedShirt = loaded.getClothing("Shirt").get(0);
            assertEquals(Color.BLUE, loadedShirt.getColor());
            assertEquals(Vibe.FORMAL, loadedShirt.getVibe());
            assertEquals(ActivityLevel.LOW, loadedShirt.getActivityLevel());
        } finally {
            Files.deleteIfExists(savedFile);
        }
    }

    @Test
    public void recommenderReturnsNullWhenIncompleteTest(@TempDir Path tempDir) throws IOException {
        Path weatherFile = tempDir.resolve("weather.txt");
        Files.writeString(weatherFile,
                "date high low humidity precip gradient wind\n" +
                "2024-01-10 75.0 55.0 40.0 0.0 20.0 5.0\n");

        WeatherLoader wl = new WeatherLoader(weatherFile.toString());
        Recommender rec = new Recommender();
        Wardrobe incomplete = new Wardrobe();

        // Missing required categories should return null
        assertNull(rec.makeRecommendation(LocalDate.of(2024, 1, 10), wl,
                Vibe.CASUAL, ActivityLevel.MEDIUM, incomplete));

        // Missing date in weather file should also return null
        assertNull(rec.makeRecommendation(LocalDate.of(2024, 1, 11), wl,
                Vibe.CASUAL, ActivityLevel.MEDIUM, incomplete));
    }

    @Test
    public void recommenderPicksBestWeatherMatchTest(@TempDir Path tempDir) throws IOException {
        Path weatherFile = tempDir.resolve("weather.txt");
        Files.writeString(weatherFile,
                "date high low humidity precip gradient wind\n" +
                "2024-01-15 55.0 42.0 85.0 12.0 13.0 10.0\n");

        WeatherLoader wl = new WeatherLoader(weatherFile.toString());
        Wardrobe w = new Wardrobe();

        // Add two outerwear options: a leather jacket vs. a polyester raincoat
        Outerwear leatherJacket = new Outerwear(OuterwearType.JACKET, Fabric.LEATHER,
                Weight.MIDWEIGHT, Color.BLACK, Vibe.CASUAL, ActivityLevel.MEDIUM);
        Outerwear raincoat = new Outerwear(OuterwearType.RAINCOAT, Fabric.POLYESTER,
                Weight.MIDWEIGHT, Color.BLUE, Vibe.CASUAL, ActivityLevel.MEDIUM);

        w.addClothing(leatherJacket);
        w.addClothing(raincoat);
        w.addClothing(new Pants(PantsType.JEANS, Fabric.DENIM, Weight.MIDWEIGHT,
                Color.BLUE, Vibe.CASUAL, ActivityLevel.MEDIUM));
        w.addClothing(new Shirt(ShirtType.TSHIRT, Fabric.COTTON, Weight.LIGHTWEIGHT,
                Color.WHITE, Vibe.CASUAL, ActivityLevel.MEDIUM));
        w.addClothing(new Shoes(ShoeType.BOOTS, Fabric.LEATHER, Weight.HEAVYWEIGHT,
                Color.BROWN, Vibe.CASUAL, ActivityLevel.MEDIUM));
        w.addClothing(new Socks(SocksType.CREW, Fabric.WOOL, Weight.MIDWEIGHT,
                Color.GRAY, Vibe.CASUAL, ActivityLevel.MEDIUM));

        Recommender rec = new Recommender();
        Outfit outfit = rec.makeRecommendation(LocalDate.of(2024, 1, 15), wl,
                Vibe.CASUAL, ActivityLevel.MEDIUM, w);

        assertNotNull(outfit);
        assertEquals(OuterwearType.RAINCOAT, outfit.getOuter().getOuterwearType());
    }
}