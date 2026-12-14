# cs62-fall-2026-final-project

## Description
This project is an interactive tool that allows students to efficiently and accurately select outfits appropriate for weather and their planned activities. We wanted to create a tool for students who don't have enough time to check the weather and properly organize their closet. First, the user will be prompted create their own username to access previously saved wardrobes, then they are prompted to add items in their wardrobe. Then they can select the option to recieve an outfit recommednation based on further entered information about their activities. They can then save their outfits, and repeat any of the previous commands. Example calls are below.

## Project Structure

The java docs are included under docs

cs62-fall-2026-final-project/

├── clothing/                 
│   ├── general/              
│   │   ├── Clothing.java        
│   │   ├── ClothingType.java     
│   │   ├── ActivityLevel.java    
│   │   ├── Vibe.java             
│   │   ├── Weight.java           
│   │   ├── Fabric.java           
│   │   └── Color.java           
│   ├── shirts/               
│   ├── pants/               
│   ├── socks/              
│   ├── outerwear/            
│   └── shoes/               
├── wardrobe_recs/           
│   ├── MainRecommender.java      
│   ├── Recommender.java          
│   ├── Wardrobe.java            
│   ├── Outfit.java               
│   ├── SavedOutfits.java         
│   ├── WeatherLoader.java       
│   ├── WeatherData.java         
│   └── Tests/                   
├── data_extraction/         
├── data/                     
├── lib/                      
├── docs/                    
├── WardrobeList.md          
└── README.md

## How to Run

Run the MainRecommender class under wardrobe_recs

## Example Calls

**1. Start the program and load the starter wardrobe**

The program asks for a username.
Each user's wardrobe is saved and reloaded automatically the next time they log in.
```
==================================================
  Welcome to the Wardrobe Recommender!
==================================================
Enter your username: maddie

Welcome back, maddie!
Current wardrobe count: 0 item(s).

==================================================
WARDROBE RECOMMENDER
==================================================
[Add Clothing]
    1 Outerwear      2 Pants         3 Shirt
    4 Shoes          5 Socks

[Your Wardrobe & Outfits]
    6 View Wardrobe               7 Remove Item
    9 View Saved Outfits          10 Load Starter Wardrobe

[Recommendations]
    8 Get Outfit Recommendation

    0 Save & Exit
--------------------------------------------------
Choose an option: 10
Wardrobe saved.
Starter wardrobe loaded!
```

Option 10 adds 8 sample items (a jacket, a hoodie, two pairs of pants, two shirts, sneakers, and socks), which is the quickest way to try a recommendation.

**2. Add your own clothing item**

Each clothing category lets you pick a type, then a fabric, weight, color, vibe, and activity level from numbered lists. This example adds a shirt:

```
Choose an option: 3

Pick a shirt type:
--------------------------------------------------
  1) [TSHIRT]
  2) [BUTTON_UP]
  ...
--------------------------------------------------
Enter a number: 1

Pick a fabric:
--------------------------------------------------
  1) [COTTON]
  ...
Enter a number: 1

[then the same style of prompt for weight, color, vibe, and activity level]

Wardrobe saved.

```

Typing something that isn't a number (like `abc`) just re-prompts with "Please enter a valid number." and never crashes.

**3. View your wardrobe**

```
Choose an option: 6

=== Wardrobe for maddie ===

Total number of clothing items: 
8

 -> OUTERWEAR (2)
────────────────────────────────────────
 1. BLACK Outerwear | COTTON | MIDWEIGHT | Vibe: CASUAL
 2. WHITE Outerwear | COTTON | HEAVYWEIGHT | Vibe: STREETWEAR

 -> PANTS (2)
────────────────────────────────────────
 1. BLUE Pants | DENIM | MIDWEIGHT | Vibe: CASUAL
 2. BLACK Pants | COTTON | MIDWEIGHT | Vibe: FORMAL

 -> SOCK (1)
────────────────────────────────────────
 1. BLACK Sock | COTTON | LIGHTWEIGHT | Vibe: CASUAL

 -> SHIRT (2)
────────────────────────────────────────
 1. WHITE Shirt | COTTON | LIGHTWEIGHT | Vibe: CASUAL
 2. WHITE Shirt | COTTON | LIGHTWEIGHT | Vibe: FORMAL

 -> SHOE (1)
────────────────────────────────────────
 1. WHITE Shoe | LEATHER | MIDWEIGHT | Vibe: CASUAL


**4. Get an outfit recommendation**

You enter a date, a vibe, and how active you'll be. The program looks up the weather for that date and picks the best-scoring item in each category.

```
```
Choose an option: 8

Enter a date for your outfit recommendation:
  Year (e.g. 2024): [year]
  Month (1-12): [month]
  Day (1-31): [day]

What is the vibe?
--------------------------------------------------
  1) [CASUAL]
  ...
--------------------------------------------------
Enter a number: 1

How active will you be today?
--------------------------------------------------
  1) [LOW]
  2) [MEDIUM]
  3) [HIGH]
--------------------------------------------------
Enter a number: 2

--------------------------------------------------
  OUTFIT FOR [date] (High: [xx.x]°F / Low: [xx.x]°F | Wind: [x.x] mph | Rain: [x.x] mm)
  Vibe: [CASUAL]  |  Activity: [MEDIUM]
--------------------------------------------------
  Outerwear : [item]
  Top       : [item]
  Bottoms   : [item]
  Shoes     : [item]
  Socks     : [item]
--------------------------------------------------
Save this outfit for your session?
  1) Yes
  2) No
Enter a number: 1
Outfit saved for this session!
```

**5. View saved outfits**

```
Choose an option: 9

Saved Outfits (1):
1:
Your Outfit (2023-11-30 | High: 62.0°F, Low: 52.0°F, Rain: 1.3mm | Vibe: SPORTY | Activity: MEDIUM):
 Outerwear: BLACK Outerwear | COTTON | MIDWEIGHT | Vibe: CASUAL
 Top: WHITE Shirt | COTTON | LIGHTWEIGHT | Vibe: FORMAL
 Bottoms: BLUE Pants | DENIM | MIDWEIGHT | Vibe: CASUAL
 Shoes: WHITE Shoe | LEATHER | MIDWEIGHT | Vibe: CASUAL
 Socks: BLACK Sock | COTTON | LIGHTWEIGHT | Vibe: CASUAL

```

**6. Remove an item**

```
Choose an option: 7
What type of clothing would you like to remove?
Enter Outerwear, Pants, Shirt, Shoe, or Sock: shirt

Select the clothing item you want to remove:
  1) [item]
  2) [item]
Enter item number: 1
Clothing item removed.
Wardrobe saved.
```

**7. Error cases**

```
That is not a valid calendar date. Please try again.
```
```
Could not generate an outfit. Either no weather data is available for [date] or your wardrobe is missing one or more required clothing categories.
```

The second message appears if the date isn't in the weather file, or if the wardrobe lacks at least one item in each of the five categories.

**8. Save and exit**

```
Choose an option: 0
Wardrobe saved.
Goodbye! See you next time.
```


