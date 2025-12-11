# Как редактировать иконки с тенями

## 📍 Где находятся файлы иконок

Все иконки с тенями находятся в папке:
```
app/src/main/res/drawable/
```

### Иконки макронутриентов (белки, углеводы, жиры):
- `ic_protein_with_shadow.xml` - иконка белка
- `ic_carbs_with_shadow.xml` - иконка углеводов
- `ic_fats_with_shadow.xml` - иконка жиров

### Иконки продуктов:
- `ic_food_banana_with_shadow.xml` - иконка банана
- `ic_food_borscht_with_shadow.xml` - иконка борща
- `ic_food_pizza_with_shadow.xml` - иконка пиццы

---

## 🎨 Как изменить размер иконки

Размер иконки задается в файле `fragment_tracker.xml`:

### Для макронутриентов (белки, углеводы, жиры):
Откройте `app/src/main/res/layout/fragment_tracker.xml` и найдите:

**Белок** (строка ~300):
```xml
<ImageView
    android:layout_width="24dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="24dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_protein_with_shadow"
    ... />
```

**Углеводы** (строка ~365):
```xml
<ImageView
    android:layout_width="24dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="24dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_carbs_with_shadow"
    ... />
```

**Жиры** (строка ~429):
```xml
<ImageView
    android:layout_width="24dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="24dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_fats_with_shadow"
    ... />
```

### Для продуктов (бананы, борщ, пицца):
**Бананы** (строка ~485):
```xml
<ImageView
    android:layout_width="48dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="48dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_food_banana_with_shadow"
    ... />
```

**Борщ** (строка ~536):
```xml
<ImageView
    android:layout_width="48dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="48dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_food_borscht_with_shadow"
    ... />
```

**Пицца** (строка ~586):
```xml
<ImageView
    android:layout_width="48dp"    ← ИЗМЕНИТЕ ЗДЕСЬ
    android:layout_height="48dp"   ← ИЗМЕНИТЕ ЗДЕСЬ
    android:src="@drawable/ic_food_pizza_with_shadow"
    ... />
```

---

## 🌑 Как изменить тень

Откройте нужный файл иконки (например, `ic_protein_with_shadow.xml`) и найдите секцию с тенью:

```xml
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <!-- Тень -->
    <item>
        <shape android:shape="oval">
            <solid android:color="#40000000" />  ← ЦВЕТ ТЕНИ (формат: #AARRGGBB)
        </shape>
    </item>
    
    <!-- Иконка -->
    <item
        android:drawable="@android:drawable/ic_menu_myplaces"
        android:top="2dp"    ← СМЕЩЕНИЕ ТЕНИ ВНИЗ
        android:left="2dp" /> ← СМЕЩЕНИЕ ТЕНИ ВПРАВО
</layer-list>
```

### Параметры тени:

1. **Цвет тени** (`android:color`):
   - Формат: `#AARRGGBB`
   - `AA` - прозрачность (00 = прозрачно, FF = непрозрачно)
   - `RRGGBB` - цвет (000000 = черный, FFFFFF = белый)
   - Примеры:
     - `#40000000` - полупрозрачный черный (текущий)
     - `#80000000` - более темная тень
     - `#20000000` - более светлая тень
     - `#40FF0000` - красная тень

2. **Смещение тени** (`android:top`, `android:left`):
   - Увеличьте значения для более заметной тени
   - Уменьшите для более тонкой тени
   - Примеры:
     - `android:top="2dp" android:left="2dp"` - легкая тень
     - `android:top="4dp" android:left="4dp"` - более выраженная тень
     - `android:top="1dp" android:left="1dp"` - едва заметная тень

3. **Форма тени** (`android:shape`):
   - `oval` - круглая тень (для макронутриентов)
   - `rectangle` - прямоугольная тень (для продуктов)
   - Можно добавить скругление: `<corners android:radius="8dp" />`

---

## 🖼️ Как заменить иконку на свою PNG

1. Подготовьте PNG файл с прозрачным фоном
2. Рекомендуемые размеры:
   - Для макронутриентов: 48x48px или 96x96px
   - Для продуктов: 96x96px или 192x192px
3. Сохраните файл с тем же именем, но расширением `.png`:
   - `ic_protein_with_shadow.png`
   - `ic_carbs_with_shadow.png`
   - `ic_fats_with_shadow.png`
   - `ic_food_banana_with_shadow.png`
   - `ic_food_borscht_with_shadow.png`
   - `ic_food_pizza_with_shadow.png`
4. Поместите файл в папку `app/src/main/res/drawable/`
5. Удалите соответствующий `.xml` файл (Android автоматически использует PNG)

**Важно:** Если вы используете PNG, тень нужно будет добавить в сам PNG файл в графическом редакторе.

---

## 📝 Пример: Как сделать более выраженную тень

Откройте `ic_protein_with_shadow.xml` и измените:

**Было:**
```xml
<item>
    <shape android:shape="oval">
        <solid android:color="#40000000" />
    </shape>
</item>
<item
    android:drawable="@android:drawable/ic_menu_myplaces"
    android:top="2dp"
    android:left="2dp" />
```

**Стало (более выраженная тень):**
```xml
<item>
    <shape android:shape="oval">
        <solid android:color="#60000000" />  <!-- Более темная -->
    </shape>
</item>
<item
    android:drawable="@android:drawable/ic_menu_myplaces"
    android:top="3dp"    <!-- Больше смещение -->
    android:left="3dp" /> <!-- Больше смещение -->
```

---

## 💡 Советы

- Для лучшего качества используйте PNG файлы высокого разрешения
- Если используете XML с векторной графикой, тень будет масштабироваться автоматически
- Экспериментируйте с прозрачностью тени (первые две цифры в цвете) для нужного эффекта
- Для продуктов можно использовать прямоугольную тень со скругленными углами








