# Food Image Files - Complete List

## Location
All files are in: **`app/src/main/res/drawable/`**

## File Naming
Files are now named after the food they represent, making it easy to know which picture goes where!

## Complete File List

### Day 1 (Saturday - First day)
- **`food_oatmeal.xml`** → Овсянка (Oatmeal) - Top position
- **`food_apple.xml`** → Яблоко (Apple) - Middle position  
- **`food_yogurt.xml`** → Йогурт (Yogurt) - Bottom position

### Day 2 (Sunday)
- **`food_omelet.xml`** → Омлет (Omelet) - Top position
- **`food_toast.xml`** → Тост (Toast) - Middle position
- **`food_salad.xml`** → Салат (Salad) - Bottom position

### Day 3 (Monday)
- **`food_chicken_breast.xml`** → Куриная грудка (Chicken Breast) - Top position
- **`food_rice.xml`** → Рис (Rice) - Middle position
- **`food_vegetables.xml`** → Овощи (Vegetables) - Bottom position

### Day 4 (Tuesday)
- **`food_salmon.xml`** → Лосось (Salmon) - Top position
- **`food_potato.xml`** → Картофель (Potato) - Middle position
- **`food_broccoli.xml`** → Брокколи (Broccoli) - Bottom position

### Day 5 (Wednesday)
- **`food_pasta.xml`** → Паста (Pasta) - Top position
- **`food_sauce.xml`** → Соус (Sauce) - Middle position
- **`food_cheese.xml`** → Сыр (Cheese) - Bottom position

### Day 6 (Friday)
- **`food_steak.xml`** → Стейк (Steak) - Top position
- **`food_buckwheat.xml`** → Гречка (Buckwheat) - Middle position
- **`food_cucumbers.xml`** → Огурцы (Cucumbers) - Bottom position

### Day 7 (Saturday - Current day)
- **`food_bananas.xml`** → Бананы (Bananas) - Top position
- **`food_borscht.xml`** → Борщ (Borscht) - Middle position
- **`food_pizza.xml`** → Пицца (Pizza) - Bottom position

## How to Replace with Your Images

### Step 1: Prepare Your Images
- **Size:** Minimum 80x80dp (recommended: 160x160px or larger)
- **Format:** PNG with transparency
- **Name them exactly as the XML files but with `.png` extension:**
  - `food_oatmeal.png`
  - `food_apple.png`
  - `food_yogurt.png`
  - ... and so on for all 21 files

### Step 2: Replace Files
1. Copy your PNG files to `app/src/main/res/drawable/`
2. Delete the XML files (or keep as backup)
3. Make sure file names match exactly (e.g., `food_oatmeal.png`)

### Step 3: Rebuild
- **Build → Clean Project**
- **Build → Rebuild Project**

## Quick Reference Table

| Food Name (Russian) | Food Name (English) | File Name |
|---------------------|---------------------|-----------|
| Овсянка | Oatmeal | `food_oatmeal` |
| Яблоко | Apple | `food_apple` |
| Йогурт | Yogurt | `food_yogurt` |
| Омлет | Omelet | `food_omelet` |
| Тост | Toast | `food_toast` |
| Салат | Salad | `food_salad` |
| Куриная грудка | Chicken Breast | `food_chicken_breast` |
| Рис | Rice | `food_rice` |
| Овощи | Vegetables | `food_vegetables` |
| Лосось | Salmon | `food_salmon` |
| Картофель | Potato | `food_potato` |
| Брокколи | Broccoli | `food_broccoli` |
| Паста | Pasta | `food_pasta` |
| Соус | Sauce | `food_sauce` |
| Сыр | Cheese | `food_cheese` |
| Стейк | Steak | `food_steak` |
| Гречка | Buckwheat | `food_buckwheat` |
| Огурцы | Cucumbers | `food_cucumbers` |
| Бананы | Bananas | `food_bananas` |
| Борщ | Borscht | `food_borscht` |
| Пицца | Pizza | `food_pizza` |

## Notes
- File names are now descriptive and match the food items
- Simply replace each XML file with a PNG file of the same name
- All 21 files are ready for your food images
- Images will automatically update when switching between dates


