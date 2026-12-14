package wardrobe_recs.Tests.deleted;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;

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
import java.util.ArrayList;

// Tests boundary values, bad inputs, and subtle behaviors across wardrobe_recs
public class EdgeCaseTests {

    @Test
    public void weatherDataThresholdsAndAverageTest() {

        LocalDate d = LocalDate.of(2024, 2, 10);

        // Just below rain (1.0 mm) and wind (15.0 mph) cutoffs
        WeatherData calm = new WeatherData(d, 70.0, 50.0, 50.0, 0.9, 20.0, 14.9);
        assertEquals(60.0, calm.getAverageF());
        assertFalse(calm.isRainy());
        assertFalse(calm.isWindy());

        // Exact rain and wind cutoffs
        WeatherData breezyRain = new WeatherData(d, 70.0, 50.0, 50.0, 1.0, 20.0, 15.0);
        assertTrue(breezyRain.isRainy());
        assertTrue(breezyRain.isWindy());

    }

    @Test
    public void weatherLoaderSkipsBadRowsAndMissingFileTest(@TempDir Path tempDir) throws IOException {
        
        Path badWeather = tempDir.resolve("bad_weather.txt");

        Files.writeString(badWeather,
                "date high low humidity precip gradient wind\n" +
                "2024-01-01 72.0 52.0 45.0 0.0 20.0 6.0\n" +
                "2024-01-02 NA 50.0 45.0 0.0 20.0 6.0\n" +
                "2024-01-03 70.0 50.0\n" +
                "2024-01-04 bad_num 50.0 45.0 0.0 20.0 6.0\n");

        WeatherLoader wl = new WeatherLoader(badWeather.toString());
        assertNotNull(wl.getData(LocalDate.of(2024, 1, 1)));
        assertNull(wl.getData(LocalDate.of(2024, 1, 2)));
        assertNull(wl.getData(LocalDate.of(2024, 1, 3)));
        assertNull(wl.getData(LocalDate.of(2024, 1, 4)));

        // Missing file should load empty without throwing
        WeatherLoader missing = new WeatherLoader(tempDir.resolve("does_not_exist.txt").toString());
        assertNull(missing.getData(LocalDate.of(2024, 1, 1)));
    }

    @Test
    public void wardrobeLegacySixFieldAndInvalidInputTest() throws IOException {

        String legacyUser = "junit_legacy_user";
        Path legacyFile = Path.of("data", "wardrobes", legacyUser + ".txt");

        try {
            Files.createDirectories(legacyFile.getParent());
            // Older 6-field line without activityLevel should default to MEDIUM
            Files.writeString(legacyFile,
                    "# category|subtype|fabric|weight|color|vibe\n" +
                    "Shirt|TSHIRT|COTTON|LIGHTWEIGHT|BLACK|CASUAL\n");

            Wardrobe loaded = Wardrobe.loadForUser(legacyUser);
            assertEquals(1, loaded.getTotalClothing());
            assertEquals(ActivityLevel.MEDIUM, loaded.getClothing("Shirt").get(0).getActivityLevel());

            // Removing an item not present should not throw
            Shirt extra = new Shirt(ShirtType.POLO, Fabric.COTTON, Weight.LIGHTWEIGHT,
                    Color.WHITE, Vibe.CASUAL, ActivityLevel.LOW);
            assertDoesNotThrow(() -> loaded.removeClothing(extra));
        } finally {
            Files.deleteIfExists(legacyFile);
        }

        // Invalid usernames should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Wardrobe.loadForUser(""));
        assertThrows(IllegalArgumentException.class, () -> Wardrobe.loadForUser("bad user!"));
        assertThrows(IllegalArgumentException.class,
                () -> Wardrobe.loadForUser("a".repeat(31)));
    }

    @Test
    public void wardrobeCorruptLineThrowsIOExceptionTest() throws IOException {
        String badUser = "junit_corrupt_user";
        Path badFile = Path.of("data", "wardrobes", badUser + ".txt");

        try {
            Files.createDirectories(badFile.getParent());
            Files.writeString(badFile, "Shirt|TSHIRT|NOT_A_FABRIC|LIGHTWEIGHT|BLACK|CASUAL\n");
            assertThrows(IOException.class, () -> Wardrobe.loadForUser(badUser));
        } finally {
            Files.deleteIfExists(badFile);
        }
    }

    @Test
    public void findBestMatchIgnoresWrongSubclassAndScoresNegativeIfNeeded() {
        WeatherData freezing = new WeatherData(LocalDate.of(2024, 1, 5),
                35.0, 20.0, 60.0, 0.0, 15.0, 5.0);

        ArrayList<Clothing> mixed = new ArrayList<>();
        // Put a Pants item inside the list when searching for Shirt
        mixed.add(new Pants(PantsType.JEANS, Fabric.DENIM, Weight.MIDWEIGHT,
                Color.BLUE, Vibe.CASUAL, ActivityLevel.MEDIUM));
        mixed.add(new Shirt(ShirtType.TANK_TOP, Fabric.LINEN, Weight.LIGHTWEIGHT,
                Color.WHITE, Vibe.CASUAL, ActivityLevel.LOW));

        // Even with a negative score in freezing weather, it is the only valid Shirt
        Shirt picked = Recommender.findBestMatch(
                mixed, Shirt.class, freezing, Vibe.CASUAL, null, ActivityLevel.LOW);
        assertNotNull(picked);
        assertEquals(ShirtType.TANK_TOP, picked.getShirtType());
    }

    @Test
    public void savedOutfitsHandlesNullAndNumbersMultipleItems() throws IOException {
        String username = "junit_saved_test";
        Path savedFile = Path.of("data", "wardrobes", username + "_savedOutfits.txt");

        try {
            Files.deleteIfExists(savedFile);

            SavedOutfits saved = new SavedOutfits(username);
            assertTrue(saved.isEmpty());

            LocalDate firstDate = LocalDate.of(2024, 4, 1);
            LocalDate secondDate = LocalDate.of(2024, 4, 2);

            WeatherData wd = new WeatherData(firstDate, 74.0, 54.0, 48.0, 0.0, 20.0, 7.0);

            Outfit first = new Outfit(
                new Outerwear(OuterwearType.WINDBREAKER, Fabric.POLYESTER, Weight.LIGHTWEIGHT, Color.BLUE, Vibe.CASUAL, ActivityLevel.MEDIUM),
                new Pants(PantsType.JEANS, Fabric.DENIM, Weight.MIDWEIGHT, Color.BLUE, Vibe.CASUAL, ActivityLevel.MEDIUM),
                new Shirt(ShirtType.TSHIRT, Fabric.COTTON, Weight.LIGHTWEIGHT, Color.WHITE, Vibe.CASUAL, ActivityLevel.MEDIUM),
                new Shoes(ShoeType.SNEAKERS, Fabric.LEATHER, Weight.MIDWEIGHT, Color.WHITE, Vibe.CASUAL, ActivityLevel.MEDIUM),
                new Socks(SocksType.CREW, Fabric.COTTON, Weight.LIGHTWEIGHT, Color.BLACK, Vibe.CASUAL, ActivityLevel.MEDIUM),
                wd,
                ActivityLevel.MEDIUM
            );

            Outfit second = new Outfit(
                new Outerwear(OuterwearType.COAT, Fabric.WOOL, Weight.HEAVYWEIGHT, Color.BLACK, Vibe.FORMAL, ActivityLevel.LOW),
                new Pants(PantsType.DRESS_PANTS, Fabric.WOOL, Weight.MIDWEIGHT, Color.BLACK, Vibe.FORMAL, ActivityLevel.LOW),
                new Shirt(ShirtType.BUTTON_UP, Fabric.COTTON, Weight.LIGHTWEIGHT, Color.WHITE, Vibe.FORMAL, ActivityLevel.LOW),
                new Shoes(ShoeType.DRESS_SHOES, Fabric.LEATHER, Weight.MIDWEIGHT, Color.BLACK, Vibe.FORMAL, ActivityLevel.LOW),
                new Socks(SocksType.CREW, Fabric.COTTON, Weight.LIGHTWEIGHT, Color.BLACK, Vibe.FORMAL, ActivityLevel.LOW),
                wd,
                ActivityLevel.LOW
            );

            // Save outfits with their respective dates
            saved.add(firstDate, first);
            saved.add(secondDate, second);

            String output = saved.toString();

            // Check that both dates were saved
            assertTrue(output.contains("Date: 2024-04-01"));
            assertTrue(output.contains("Date: 2024-04-02"));

            // Check that both outfits were saved
            assertTrue(output.contains("Outfit #1:"));
            assertTrue(output.contains("CASUAL"));
            assertTrue(output.contains("FORMAL"));

            // Verify saved data persists after reloading from file
            SavedOutfits reloaded = new SavedOutfits(username);
            String reloadedOutput = reloaded.toString();

            assertTrue(reloadedOutput.contains("2024-04-01"));
            assertTrue(reloadedOutput.contains("2024-04-02"));
            assertTrue(reloadedOutput.contains("CASUAL"));
            assertTrue(reloadedOutput.contains("FORMAL"));

        } 
        finally {
                Files.deleteIfExists(savedFile);
        }
    }

    public static void main(String[] args) {
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(org.junit.platform.engine.discovery.DiscoverySelectors
                        .selectClass(EdgeCaseTests.class))
                .build();

        Launcher launcher = LauncherFactory.create();
        launcher.execute(request);

        System.out.println("EdgeCaseTests completed!");
    }
}