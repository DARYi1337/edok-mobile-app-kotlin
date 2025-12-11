# How to Replace Food Placeholder Images

## Placeholder Files Location
The food placeholder images are located in:
**`app/src/main/res/drawable/`**

## Placeholder Files

1. **`food_placeholder_1.xml`** - For the first food item (top card)
2. **`food_placeholder_2.xml`** - For the second food item (middle card)
3. **`food_placeholder_3.xml`** - For the third food item (bottom card)

## How to Replace

### Option 1: Replace with PNG Images (Recommended)

1. **Create your food images:**
   - Size: 80x80dp minimum (recommended: 160x160px or larger)
   - Format: PNG with transparency
   - Name them:
     - `food_placeholder_1.png`
     - `food_placeholder_2.png`
     - `food_placeholder_3.png`

2. **Replace the files:**
   - Copy your PNG files to `app/src/main/res/drawable/`
   - Replace the existing `food_placeholder_1.xml`, `food_placeholder_2.xml`, `food_placeholder_3.xml` files
   - Or delete the XML files and add PNG files with the same names

3. **Update the code (if using PNG):**
   - The code already references `R.drawable.food_placeholder_1`, `food_placeholder_2`, `food_placeholder_3`
   - If you use PNG files with the same names, they will automatically be used

### Option 2: Keep XML and Replace Content

If you want to keep using XML drawables, you can edit the placeholder files to use your images:

1. Open `food_placeholder_1.xml` (or 2, 3)
2. Replace the content with:
   ```xml
   <?xml version="1.0" encoding="utf-8"?>
   <bitmap xmlns:android="http://schemas.android.com/apk/res/android"
       android:src="@drawable/your_food_image_1" />
   ```
3. Add your actual food images as PNG files in the drawable folder
4. Reference them in the XML

## Current Food Items by Day

### Day 1 (Saturday):
- Food 1: Овсянка (Oatmeal)
- Food 2: Яблоко (Apple)
- Food 3: Йогурт (Yogurt)

### Day 2 (Sunday):
- Food 1: Омлет (Omelet)
- Food 2: Тост (Toast)
- Food 3: Салат (Salad)

### Day 3 (Monday):
- Food 1: Куриная грудка (Chicken Breast)
- Food 2: Рис (Rice)
- Food 3: Овощи (Vegetables)

### Day 4 (Tuesday):
- Food 1: Лосось (Salmon)
- Food 2: Картофель (Potato)
- Food 3: Брокколи (Broccoli)

### Day 5 (Wednesday):
- Food 1: Паста (Pasta)
- Food 2: Соус (Sauce)
- Food 3: Сыр (Cheese)

### Day 6 (Friday):
- Food 1: Стейк (Steak)
- Food 2: Гречка (Buckwheat)
- Food 3: Огурцы (Cucumbers)

### Day 7 (Saturday - Current):
- Food 1: Бананы (Bananas)
- Food 2: Борщ (Borscht)
- Food 3: Пицца (Pizza)

## Notes

- After replacing files, rebuild the project: **Build → Clean Project → Rebuild Project**
- Images will automatically update when you switch between dates
- Each day shows 3 different food items
- Food items animate smoothly when switching dates


