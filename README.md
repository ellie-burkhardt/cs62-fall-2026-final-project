# Outfit Recommendations Based on Activity and Historical Weather Data

**CSCI 062: Data Structures and Advanced Programming, Fall 2026**
**Team** Ellie Burkhardt and Maddie Pham

## Summary
This project is an command-line application that recommends an outfit from the user's wardrobe based on weather and how active they plan to be. 
Users log in with a username, build a digital wardrobe by adding clothing items, and then choose a date, a vibe, and an activity level. The program looks up that date in a dataset of 1,095 days of historical weather data in Claremont, California built from the NOAA API and the ERA5
dataset. It scores every item in the wardrobe against the weather and the user's preferences. It then picks the highest scoring tiem from each 
clothing category to compile an outfit. Each user's wardrobe and saved outfits are stores in files, so they are still available the enxt time 
the user logs in. 

## Documentation

## How to Run

Run the program from the repositry root. It reads the weather data and saves wardrobes in the 'data/' folder.

**Option 1: VS Code**
Open the repository folder, open 'wardrobe_recs/MainRecommender.java', and click **Run**

**Option 2: Terminal (macOS/Linux)**
Open Terminal on your Mac and located the shared project folder, it should be titled cs62-fall-2026-final-project. Navigate to this folder in 
the terminal. Then run the following commands: 

    mkdir -p bin
    javac -d bin $(find clothing wardrobe_recs -name "*.java")
    java -cp bin wardrobe_recs.MainRecommender

First, you will be asked to enter a username. A new username starts with an empty wardrobe, which a returning username loads that user's saved
wardrobe. 

    ```
    Welcome to the Wardrobe Recommender!
    Enter your username: ellie

    Welcome, ellie!
    Your wardrobe currently contains 9 items.
    ```

After entering your username, the program will show this menu 

    ```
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
    ```

## Example Calls

### Add a Clothing Item (Options 1-5)

Pick a category, then answer each prompt with a number. The example below adds a midweight denim jacket in black, with a business vibe and a medium activity level

    ```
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

    ------------------------------------------------------------
    Enter a number: 1
    ------------------------------------------------------------
    Pick an outerwear type:
    1: JACKET
    2: COAT
    3: RAINCOAT
    4: WINDBREAKER
    5: SWEATER
    6: VEST
    ------------------------------------------------------------
    Enter a number: 1
    ------------------------------------------------------------
    Pick a fabric:
    1: COTTON
    2: DENIM
    3: LINEN
    4: POLYESTER
    5: WOOL
    6: LEATHER
    ------------------------------------------------------------
    Enter a number: 2
    ------------------------------------------------------------
    Pick a weight:
    1: LIGHTWEIGHT
    2: MIDWEIGHT
    3: HEAVYWEIGHT
    ------------------------------------------------------------
    Enter a number: 2
    ------------------------------------------------------------
    Pick a color:
    1: BLACK
    2: WHITE
    3: GRAY
    4: BLUE
    5: RED
    6: GREEN
    7: KHAKI
    8: BROWN
    ------------------------------------------------------------
    Enter a number: 1
    ------------------------------------------------------------
    Pick a vibe:
    1: CASUAL
    2: FORMAL
    3: SPORTY
    4: BUSINESS
    5: STREETWEAR
    ------------------------------------------------------------
    Enter a number: 4
    ------------------------------------------------------------
    Pick an Activity Level:
    1: LOW
    2: MEDIUM
    3: HIGH
    ------------------------------------------------------------
    Enter a number: 2
    ------------------------------------------------------------
    Adding clothing with type: Outerwear
    Wardrobe successfully saved!
    ```

### View The Wardobe (Option 6)

    ```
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

    ------------------------------------------------------------
    Enter a number: 6
    ------------------------------------------------------------

    Total number of clothing items: 
    10

    -> OUTERWEAR (4)
    ────────────────────────────────────────
        1. BLACK JACKET | COTTON | MIDWEIGHT | Vibe: CASUAL
        2. WHITE JACKET | COTTON | HEAVYWEIGHT | Vibe: STREETWEAR
        3. BLACK JACKET | DENIM | MIDWEIGHT | Vibe: BUSINESS
        4. BLACK JACKET | DENIM | MIDWEIGHT | Vibe: BUSINESS

    -> PANTS (2)
    ────────────────────────────────────────
        1. BLUE JEANS | DENIM | MIDWEIGHT | Vibe: CASUAL
        2. BLACK JEANS | COTTON | MIDWEIGHT | Vibe: FORMAL

    -> SOCK (1)
    ────────────────────────────────────────
        1. BLACK CREW | COTTON | LIGHTWEIGHT | Vibe: CASUAL

    -> SHIRT (2)
    ────────────────────────────────────────
        1. WHITE TSHIRT | COTTON | LIGHTWEIGHT | Vibe: CASUAL
        2. WHITE BUTTON_UP | COTTON | LIGHTWEIGHT | Vibe: FORMAL

    -> SHOE (1)
    ────────────────────────────────────────
        1. WHITE SNEAKERS | LEATHER | MIDWEIGHT | Vibe: CASUAL
    ```

### Get An Outfit Recommendation (Option 8)

Enter a date, a vibe, and an activity level. The program then prints the recommended outfit and asks whether to save it.
    
    ```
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

    ------------------------------------------------------------
    Enter a number: 8
    ------------------------------------------------------------
    Weather data is available  November 22nd, 2023 through November 20th, 2026
    Unfortunately, the following dates contain incomplete data
    and are not available for recommendations:
    - 2025-05-27
    - 2025-05-28
    - 2026-01-05
    - 2026-11-15
    - 2026-11-16
    - 2026-11-17
    - 2026-11-18
    - 2026-11-19
    - 2026-11-20

    Please enter a date
    Year: 2025
    Month (as an integer): 12
    Day: 11

    ------------------------------------------------------------
    What is the vibe?
    1: CASUAL
    2: FORMAL
    3: SPORTY
    4: BUSINESS
    5: STREETWEAR
    ------------------------------------------------------------
    Enter a number: 1
    ------------------------------------------------------------
    How active will you be today?
    1: LOW
    2: MEDIUM
    3: HIGH
    ------------------------------------------------------------
    Enter a number: 2
    ------------------------------------------------------------
    Your Outfit:
    Outerwear: BLACK JACKET | COTTON | MIDWEIGHT | Vibe: CASUAL
    Top: WHITE TSHIRT | COTTON | LIGHTWEIGHT | Vibe: CASUAL
    Bottoms: BLUE JEANS | DENIM | MIDWEIGHT | Vibe: CASUAL
    Shoes: WHITE SNEAKERS | LEATHER | MIDWEIGHT | Vibe: CASUAL
    Socks: BLACK CREW | COTTON | LIGHTWEIGHT | Vibe: CASUAL

    Would you like to save this outfit? 
    1: YES 
    2: NO
    ------------------------------------------------------------
    Enter a number: 1
    ------------------------------------------------------------
    Outfit successfully saved!
    ```

    Please note that o get a recommendation, the wardrobe needs at least one item in each category (outerwear, pants, 
    shirts, shoes, and socks).

### View Saved Outfits (Option 9)

    ```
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

    ------------------------------------------------------------
    Enter a number: 9
    ------------------------------------------------------------
    You have 1 saved dates

    Date: 2025-12-11
    Outfit #1:
    Outerwear: BLACK JACKET | COTTON | MIDWEIGHT | Vibe: CASUAL
    Top: WHITE TSHIRT | COTTON | LIGHTWEIGHT | Vibe: CASUAL
    Bottoms: BLUE JEANS | DENIM | MIDWEIGHT | Vibe: CASUAL
    Shoes: WHITE SNEAKERS | LEATHER | MIDWEIGHT | Vibe: CASUAL
    Socks: BLACK CREW | COTTON | LIGHTWEIGHT | Vibe: CASUAL
    ```

### Remove An Item (Option 7)

Choose an item to remove from the wardrobe. The updates wardrobe is saved automatically.

    ```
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

    ------------------------------------------------------------
    Enter a number: 7
    ------------------------------------------------------------
    What type of clothing would you like to remove?
    ------------------------------------------------------------
    Enter Outerwear, Pants, Shirt, Shoe, or Sock:
    Outerwear
    ------------------------------------------------------------
    Select the clothing item you want to remove:
    1. BLACK JACKET | COTTON | MIDWEIGHT | Vibe: CASUAL
    2. BLACK JACKET | DENIM | MIDWEIGHT | Vibe: BUSINESS
    3. BLACK JACKET | DENIM | MIDWEIGHT | Vibe: BUSINESS
    ------------------------------------------------------------
    2
    ------------------------------------------------------------
    Clothing successfully removed!
    Wardrobe successfully saved!
    ------------------------------------------------------------
    ```

### Error Cases 
The following actions may cause an error.
- **Invalid Username**: A username with spaces or symbols will be rejected by the program.
- **Date Outside the Dataset**: No recommendation is made. 
- **Missing a Category of Clothing**: No recommendation is made until the wardrobe has at least one item in each category.
- **Viewing saved outfits before saving any:** there is nothing to display.

### Exit (Option 0)

This terminates the application.

## Weather Dataset
`claremont_weather_data.txt` holds daily weather for Claremont, California, from November 22, 2023 through November 20, 
2026 (1,095 records, 1,086 of them complete). Each record has seven fields:

- Date
- Daily high temperature (°F)
- Daily low temperature (°F)
- Relative humidity (%)
- Change in temperature / temperature gradient (°F)
- Wind speed (mph)
- Precipitation

High and low temperatures, precipitation, and wind speed come from the NOAA API. Relative humidity was calculated from ERA5 
temperature and dewpoint measurements using the Magnus formula. The code used to build the dataset is in `data_extraction/`.

## Data Structures

| Class | Structure | Purpose |
|---|---|---|
| `Wardrobe` | `HashMap<String, ArrayList<Clothing>>` | Maps each clothing category to its items. Looking up a category takes O(1) on average. |
| `WeatherLoader` | `HashMap<LocalDate, WeatherData>` | Maps each date to its weather record. Looking up a date takes O(1) on average. |
| `SavedOutfits` | `HashMap<LocalDate, ArrayList<Outfit>>` | Maps each date to the outfits saved for it, so more than one outfit can be saved per day. |
| `Recommender` | `ArrayList` | Holds each category's items temporarily while they are scored. |

## Saved Files

| File | Contents |
|---|---|
| `data/wardrobes/<username>.txt` | The user's wardrobe, one item per line |
| `data/wardrobes/<username>_savedOutfits.txt` | The user's saved outfits, stored with Java serialization |

## Project Structure

```
clothing/          Clothing classes and enums (general, outerwear, pants, shirts, shoes, socks)
wardrobe_recs/     Main program: MainRecommender, Wardrobe, Recommender, WeatherLoader,
                   WeatherData, Outfit, SavedOutfits
data/              Weather dataset and saved user files
data_extraction/   Code used to build the weather dataset
docs/              Generated JavaDoc
```

## Known Limitations

- Weather data covers only Claremont, California, so recommendations are not accurate for other locations.
- Recommendations are only available for dates in the dataset.
- Wardrobe files are plain text, and usernames have no passwords. Anyone with access to the computer can read or change them.

## Sources and Acknowledgments

- Weather data: the NOAA API and the ERA5 reanalysis dataset.
- The scoring values in the recommendation algorithm were assigned with the help of generative AI (ChatGPT). This is noted in the file header.
- The `Serializable` code in `SavedOutfits` is based on the GeeksforGeeks and Oracle Java documentation. Both are cited in that file.
- GeeksforGeeks pages used for username validation and file reading are cited in `Wardrobe`.
- The terminal commands used to compile and run the project were partially created with the assistance of generative AI (Google Gemini).
