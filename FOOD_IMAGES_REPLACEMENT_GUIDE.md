# Food Images Replacement Guide

## Overview
You have **21 placeholder files** (7 days × 3 food positions) that you can replace with your own food images.

## File Location
All placeholder files are in: **`app/src/main/res/drawable/`**

## File Naming Convention

Files are named: **`food_dayX_posY.xml`** where:
- **X** = Day number (1-7)
- **Y** = Position number (1-3, top to bottom)

## Complete File List

### Day 1 (Saturday - First day in selector)
- `food_day1_pos1.xml` → **Овсянка** (Oatmeal) - Top card
- `food_day1_pos2.xml` → **Яблоко** (Apple) - Middle card
- `food_day1_pos3.xml` → **Йогурт** (Yogurt) - Bottom card

### Day 2 (Sunday)
- `food_day2_pos1.xml` → **Омлет** (Omelet) - Top card
- `food_day2_pos2.xml` → **Тост** (Toast) - Middle card
- `food_day2_pos3.xml` → **Салат** (Salad) - Bottom card

### Day 3 (Monday)
- `food_day3_pos1.xml` → **Куриная грудка** (Chicken Breast) - Top card
- `food_day3_pos2.xml` → **Рис** (Rice) - Middle card
- `food_day3_pos3.xml` → **Овощи** (Vegetables) - Bottom card

### Day 4 (Tuesday)
- `food_day4_pos1.xml` → **Лосось** (Salmon) - Top card
- `food_day4_pos2.xml` → **Картофель** (Potato) - Middle card
- `food_day4_pos3.xml` → **Брокколи** (Broccoli) - Bottom card

### Day 5 (Wednesday)
- `food_day5_pos1.xml` → **Паста** (Pasta) - Top card
- `food_day5_pos2.xml` → **Соус** (Sauce) - Middle card
- `food_day5_pos3.xml` → **Сыр** (Cheese) - Bottom card

### Day 6 (Friday)
- `food_day6_pos1.xml` → **Стейк** (Steak) - Top card
- `food_day6_pos2.xml` → **Гречка** (Buckwheat) - Middle card
- `food_day6_pos3.xml` → **Огурцы** (Cucumbers) - Bottom card

### Day 7 (Saturday - Current/Selected day)
- `food_day7_pos1.xml` → **Бананы** (Bananas) - Top card
- `food_day7_pos2.xml` → **Борщ** (Borscht) - Middle card
- `food_day7_pos3.xml` → **Пицца** (Pizza) - Bottom card

## How to Replace with PNG Images

### Method 1: Replace XML with PNG (Recommended)

1. **Prepare your images:**
   - Size: Minimum 80x80dp (recommended: 160x160px or larger)
   - Format: PNG with transparency
   - Name them exactly as the XML files but with `.png` extension:
     - `food_day1_pos1.png`
     - `food_day1_pos2.png`
     - `food_day1_pos3.png`
     - ... and so on for all 21 files

2. **Replace the files:**
   - Delete the XML files (or keep them as backup)
   - Copy your PNG files to `app/src/main/res/drawable/`
   - Make sure the names match exactly (e.g., `food_day1_pos1.png`)

3. **Rebuild:**
   - Build → Clean Project
   - Build → Rebuild Project

### Method 2: Keep XML and Reference PNG

1. **Add your PNG images** to `app/src/main/res/drawable/` with any names (e.g., `oatmeal.png`, `apple.png`)

2. **Edit the XML files** to reference your images:
   ```xml
   <?xml version="1.0" encoding="utf-8"?>
   <bitmap xmlns:android="http://schemas.android.com/apk/res/android"
       android:src="@drawable/your_image_name" />
   ```

## Quick Reference Table

| Day | Position | Food Name | File Name |
|-----|----------|-----------|-----------|
| 1 | 1 | Овсянка | `food_day1_pos1` |
| 1 | 2 | Яблоко | `food_day1_pos2` |
| 1 | 3 | Йогурт | `food_day1_pos3` |
| 2 | 1 | Омлет | `food_day2_pos1` |
| 2 | 2 | Тост | `food_day2_pos2` |
| 2 | 3 | Салат | `food_day2_pos3` |
| 3 | 1 | Куриная грудка | `food_day3_pos1` |
| 3 | 2 | Рис | `food_day3_pos2` |
| 3 | 3 | Овощи | `food_day3_pos3` |
| 4 | 1 | Лосось | `food_day4_pos1` |
| 4 | 2 | Картофель | `food_day4_pos2` |
| 4 | 3 | Брокколи | `food_day4_pos3` |
| 5 | 1 | Паста | `food_day5_pos1` |
| 5 | 2 | Соус | `food_day5_pos2` |
| 5 | 3 | Сыр | `food_day5_pos3` |
| 6 | 1 | Стейк | `food_day6_pos1` |
| 6 | 2 | Гречка | `food_day6_pos2` |
| 6 | 3 | Огурцы | `food_day6_pos3` |
| 7 | 1 | Бананы | `food_day7_pos1` |
| 7 | 2 | Борщ | `food_day7_pos2` |
| 7 | 3 | Пицца | `food_day7_pos3` |

## Notes

- **Image size:** 80x80dp minimum (160x160px recommended)
- **Format:** PNG with transparency works best
- **After replacement:** Clean and rebuild the project
- **Testing:** Switch between dates to see different food images
- **Position:** pos1 = top card, pos2 = middle card, pos3 = bottom card

## Example Workflow

1. Take photos of your food items
2. Resize them to 160x160px (or larger)
3. Save as PNG files with names like `food_day1_pos1.png`
4. Copy all 21 PNG files to `app/src/main/res/drawable/`
5. Delete the old XML placeholder files (or keep as backup)
6. Clean and rebuild the project
7. Test by switching between dates in the app


