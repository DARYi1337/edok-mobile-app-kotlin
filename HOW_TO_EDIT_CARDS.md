# Инструкция по редактированию плашек нутриентов и продуктов

## 📍 Расположение файла

Все плашки находятся в файле:
```
app/src/main/res/layout/fragment_tracker.xml
```

---

## 🥗 ПЛАШКИ НУТРИЕНТОВ (Белки, Углеводы, Жиры)

### Расположение в файле:
- **Белок (Protein)**: строки ~255-327
- **Углеводы (Carbohydrates)**: строки ~329-401
- **Жиры (Fats)**: строки ~403-475

### Родительский контейнер:
```xml
<LinearLayout
    android:id="@+id/llMacronutrients"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginStart="0dp"
    android:layout_marginTop="16dp"
    android:layout_marginEnd="0dp"
    android:orientation="horizontal"
    ...>
```

**Параметры родительского контейнера:**
- `android:layout_width` - ширина контейнера (0dp = растягивается по ширине родителя)
- `android:layout_height` - высота контейнера (wrap_content = по содержимому)
- `android:orientation` - ориентация: "horizontal" (горизонтально) или "vertical" (вертикально)
- `android:layout_marginStart` - отступ слева
- `android:layout_marginEnd` - отступ справа
- `android:layout_marginTop` - отступ сверху
- `android:layout_marginBottom` - отступ снизу

---

### Структура каждой карточки нутриента:

```xml
<androidx.cardview.widget.CardView
    android:layout_width="0dp"          ← ШИРИНА КАРТОЧКИ
    android:layout_height="wrap_content" ← ВЫСОТА КАРТОЧКИ
    android:layout_marginEnd="2dp"      ← ОТСТУП СПРАВА (между карточками)
    android:layout_weight="1"           ← ВЕС (для равномерного распределения)
    app:cardCornerRadius="12dp"         ← СКРУГЛЕНИЕ УГЛОВ
    app:cardElevation="12dp"            ← ВЫСОТА ТЕНИ
    app:cardBackgroundColor="@color/white" ← ЦВЕТ ФОНА
    app:strokeWidth="1dp"               ← ТОЛЩИНА ОБВОДКИ
    app:strokeColor="@color/light_grey" ← ЦВЕТ ОБВОДКИ
    app:cardUseCompatPadding="true">    ← ОТСТУПЫ ДЛЯ ТЕНИ
```

**Параметры CardView:**
- `android:layout_width` - ширина: "0dp" (с weight), "wrap_content" (по содержимому), "200dp" (фиксированная)
- `android:layout_height` - высота: "wrap_content" (по содержимому), "100dp" (фиксированная)
- `android:layout_marginStart` - отступ слева
- `android:layout_marginEnd` - отступ справа
- `android:layout_marginTop` - отступ сверху
- `android:layout_marginBottom` - отступ снизу
- `android:layout_weight` - вес для распределения пространства (уберите для независимости)
- `app:cardCornerRadius` - скругление углов
- `app:cardElevation` - высота тени (больше = тень заметнее)
- `app:cardBackgroundColor` - цвет фона карточки
- `app:strokeWidth` - толщина обводки
- `app:strokeColor` - цвет обводки

---

### Внутренний контейнер (LinearLayout):

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"    ← ОРИЕНТАЦИЯ: horizontal/vertical
    android:gravity="center_vertical"   ← ВЫРАВНИВАНИЕ: center, center_vertical, center_horizontal
    android:padding="16dp">             ← ВНУТРЕННИЕ ОТСТУПЫ
```

**Параметры:**
- `android:orientation` - "horizontal" (элементы рядом) или "vertical" (элементы друг под другом)
- `android:gravity` - выравнивание содержимого
- `android:padding` - внутренние отступы со всех сторон
- `android:paddingStart`, `android:paddingEnd`, `android:paddingTop`, `android:paddingBottom` - отступы с конкретных сторон

---

### Текст "150г" (количество):

```xml
<TextView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="150г"                ← ТЕКСТ
    android:textColor="@color/dark_grey" ← ЦВЕТ ТЕКСТА
    android:textSize="18sp"            ← РАЗМЕР ТЕКСТА
    android:textStyle="bold" />        ← СТИЛЬ: bold, normal, italic
```

**Параметры TextView:**
- `android:text` - текст (можно использовать `@string/название` для строковых ресурсов)
- `android:textColor` - цвет текста
- `android:textSize` - размер текста (sp - масштабируемые пиксели)
- `android:textStyle` - стиль: "bold" (жирный), "normal", "italic"
- `android:layout_width` - ширина: "wrap_content" (по тексту), "match_parent" (на всю ширину)
- `android:layout_height` - высота: "wrap_content" (по тексту)

---

### Текст "Белок" / "Углеводы" / "Жиры" (название):

```xml
<TextView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginTop="4dp"     ← ОТСТУП СВЕРХУ
    android:text="@string/protein"     ← ТЕКСТ (из strings.xml)
    android:textColor="@color/light_grey"
    android:textSize="12sp" />
```

---

### Круговой прогресс-бар:

```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:layout_width="60dp"        ← ШИРИНА КОНТЕЙНЕРА
    android:layout_height="60dp"       ← ВЫСОТА КОНТЕЙНЕРА
    android:layout_marginStart="8dp">  ← ОТСТУП СЛЕВА

    <ProgressBar
        android:id="@+id/progressProtein"
        android:layout_width="60dp"    ← ШИРИНА ПРОГРЕСС-БАРА
        android:layout_height="60dp"   ← ВЫСОТА ПРОГРЕСС-БАРА
        android:max="100"              ← МАКСИМАЛЬНОЕ ЗНАЧЕНИЕ
        android:progress="75"          ← ТЕКУЩЕЕ ЗНАЧЕНИЕ (0-100)
        android:progressDrawable="@drawable/circular_progress_protein" />
```

**Параметры ProgressBar:**
- `android:layout_width` - ширина прогресс-бара
- `android:layout_height` - высота прогресс-бара
- `android:max` - максимальное значение (обычно 100)
- `android:progress` - текущее значение (0-100)
- `android:progressDrawable` - drawable для отображения (цвета и стиль)

---

### Иконка внутри прогресс-бара:

```xml
<ImageView
    android:layout_width="18dp"        ← ШИРИНА ИКОНКИ
    android:layout_height="18dp"       ← ВЫСОТА ИКОНКИ
    android:src="@drawable/ic_protein_with_shadow" ← ИСТОЧНИК ИКОНКИ
    android:scaleType="fitCenter" />   ← МАСШТАБИРОВАНИЕ
```

**Параметры ImageView:**
- `android:layout_width` - ширина иконки
- `android:layout_height` - высота иконки
- `android:src` - источник изображения (`@drawable/название`)
- `android:scaleType` - масштабирование: "fitCenter", "centerCrop", "fitXY"

---

## 🍌 ПЛАШКИ ПРОДУКТОВ (Бананы, Борщ, Пицца)

### Расположение в файле:
- **Бананы (Bananas)**: строки ~512-560
- **Борщ (Borscht)**: строки ~562-610
- **Пицца (Pizza)**: строки ~612-660

### Родительский контейнер:
```xml
<LinearLayout
    android:id="@+id/llFoodItems"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    ...>
```

---

### Структура карточки продукта:

```xml
<androidx.cardview.widget.CardView
    android:layout_width="match_parent" ← ШИРИНА (match_parent = на всю ширину родителя)
    android:layout_height="wrap_content"
    android:layout_marginBottom="12dp"  ← ОТСТУП СНИЗУ
    app:cardCornerRadius="12dp"
    app:cardElevation="12dp"
    ...>
```

---

### Иконка продукта:

```xml
<ImageView
    android:layout_width="72dp"        ← ШИРИНА ИКОНКИ
    android:layout_height="72dp"       ← ВЫСОТА ИКОНКИ
    android:src="@drawable/ic_food_banana_with_shadow"
    android:scaleType="fitCenter"
    android:background="@color/light_grey" /> ← ФОН ИКОНКИ
```

---

### Текст названия продукта:

```xml
<TextView
    android:text="Бананы"              ← ТЕКСТ
    android:textColor="@color/dark_grey"
    android:textSize="16sp"            ← РАЗМЕР
    android:textStyle="bold" />
```

---

### Текст веса продукта:

```xml
<TextView
    android:text="100г"                ← ТЕКСТ
    android:layout_marginTop="4dp"     ← ОТСТУП СВЕРХУ
    android:textColor="@color/light_grey"
    android:textSize="14sp" />
```

---

## 🎨 Цвета (в app/src/main/res/values/colors.xml):

- `@color/white` - белый
- `@color/dark_grey` - темно-серый (для текста)
- `@color/light_grey` - светло-серый (для подписей)
- `@color/light_green` - светло-зеленый (#CDFB7C)

---

## 📝 Строки (в app/src/main/res/values/strings.xml):

- `@string/protein` - "Белок"
- `@string/carbohydrates` - "Углеводы"
- `@string/fats` - "Жиры"

---

---

## 📍 КАК ПЕРЕМЕЩАТЬ ПЛАШКИ (Позиционирование)

### Основные параметры для перемещения:

#### 1. **Отступы (Margins) - перемещение плашки относительно других элементов:**

```xml
android:layout_marginStart="16dp"   ← ОТСТУП СЛЕВА (перемещает вправо)
android:layout_marginEnd="16dp"     ← ОТСТУП СПРАВА (перемещает влево)
android:layout_marginTop="16dp"     ← ОТСТУП СВЕРХУ (перемещает вниз)
android:layout_marginBottom="16dp"  ← ОТСТУП СНИЗУ (перемещает вверх)
```

**Как работает:**
- `marginStart` - добавляет отступ слева, плашка сдвигается **вправо**
- `marginEnd` - добавляет отступ справа, плашка сдвигается **влево**
- `marginTop` - добавляет отступ сверху, плашка сдвигается **вниз**
- `marginBottom` - добавляет отступ снизу, плашка сдвигается **вверх**

**Примеры:**
```xml
<!-- Сдвинуть плашку вправо на 20dp -->
android:layout_marginStart="20dp"

<!-- Сдвинуть плашку влево на 20dp -->
android:layout_marginEnd="20dp"

<!-- Сдвинуть плашку вниз на 30dp -->
android:layout_marginTop="30dp"

<!-- Сдвинуть плашку вверх на 10dp -->
android:layout_marginBottom="10dp"
```

---

#### 2. **ConstraintLayout параметры (для основного контейнера):**

Плашки находятся внутри `ConstraintLayout`, поэтому можно использовать constraints:

```xml
app:layout_constraintStart_toStartOf="parent"    ← ПРИВЯЗКА К ЛЕВОМУ КРАЮ
app:layout_constraintEnd_toEndOf="parent"        ← ПРИВЯЗКА К ПРАВОМУ КРАЮ
app:layout_constraintTop_toTopOf="parent"        ← ПРИВЯЗКА К ВЕРХНЕМУ КРАЮ
app:layout_constraintBottom_toBottomOf="parent"  ← ПРИВЯЗКА К НИЖНЕМУ КРАЮ
app:layout_constraintTop_toBottomOf="@+id/другой_элемент"  ← ПОД ДРУГИМ ЭЛЕМЕНТОМ
app:layout_constraintStart_toEndOf="@+id/другой_элемент"   ← СПРАВА ОТ ДРУГОГО ЭЛЕМЕНТА
```

**Примеры:**
```xml
<!-- Привязать к левому краю с отступом 16dp -->
app:layout_constraintStart_toStartOf="parent"
android:layout_marginStart="16dp"

<!-- Расположить справа от другого элемента -->
app:layout_constraintStart_toEndOf="@+id/cardCalories"
android:layout_marginStart="8dp"

<!-- Расположить под другим элементом -->
app:layout_constraintTop_toBottomOf="@+id/tvRecentlyLogged"
android:layout_marginTop="16dp"
```

---

#### 3. **Gravity - выравнивание внутри контейнера:**

```xml
android:gravity="center"              ← ВЫРАВНИВАНИЕ СОДЕРЖИМОГО ВНУТРИ
android:gravity="start"               ← ВЫРАВНИВАНИЕ ВЛЕВО
android:gravity="end"                 ← ВЫРАВНИВАНИЕ ВПРАВО
android:gravity="center_vertical"     ← ПО ВЕРТИКАЛИ ПО ЦЕНТРУ
android:gravity="center_horizontal"   ← ПО ГОРИЗОНТАЛИ ПО ЦЕНТРУ
```

**Для самого элемента в родителе:**
```xml
android:layout_gravity="center"       ← ВЫРАВНИВАНИЕ САМОГО ЭЛЕМЕНТА
android:layout_gravity="start"        ← ВЛЕВО
android:layout_gravity="end"          ← ВПРАВО
```

---

### 🎯 ПРАКТИЧЕСКИЕ ПРИМЕРЫ:

#### Пример 1: Сдвинуть плашку нутриента вправо
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginStart="50dp"  ← УВЕЛИЧИТЬ ЭТО ЗНАЧЕНИЕ
    ...>
```

#### Пример 2: Сдвинуть плашку влево
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginEnd="50dp"    ← УВЕЛИЧИТЬ ЭТО ЗНАЧЕНИЕ
    ...>
```

#### Пример 3: Сдвинуть плашку вниз
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginTop="50dp"    ← УВЕЛИЧИТЬ ЭТО ЗНАЧЕНИЕ
    ...>
```

#### Пример 4: Сдвинуть плашку вверх
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginBottom="50dp" ← УВЕЛИЧИТЬ ЭТО ЗНАЧЕНИЕ
    ...>
```

#### Пример 5: Расположить плашку по центру экрана
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintTop_toTopOf="parent"
    app:layout_constraintBottom_toBottomOf="parent"
    ...>
```

#### Пример 6: Расположить плашку справа от другой плашки
```xml
<androidx.cardview.widget.CardView
    android:id="@+id/cardProtein"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    ...>

<androidx.cardview.widget.CardView
    android:id="@+id/cardCarbs"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:layout_constraintStart_toEndOf="@+id/cardProtein"  ← СПРАВА ОТ БЕЛКА
    android:layout_marginStart="8dp"                        ← ОТСТУП МЕЖДУ НИМИ
    ...>
```

---

### 📐 ЕДИНИЦЫ ИЗМЕРЕНИЯ:

- **dp** (density-independent pixels) - используется для размеров и отступов
  - Рекомендуется использовать dp для всех размеров
  - 1dp ≈ 1px на экране 160dpi
  - Автоматически масштабируется на разных экранах

- **sp** (scale-independent pixels) - используется для текста
  - Учитывает настройки размера шрифта пользователя

**Типичные значения:**
- Маленький отступ: `4dp`, `8dp`
- Средний отступ: `16dp`, `24dp`
- Большой отступ: `32dp`, `48dp`

---

## 💡 Советы:

1. **Для независимых плашек:** Уберите `android:layout_weight` и используйте фиксированные размеры (`200dp`) или `wrap_content`
2. **Для изменения расположения:** Используйте `android:layout_marginStart`, `android:layout_marginEnd`, `android:layout_marginTop`, `android:layout_marginBottom`
3. **Для изменения размера:** Измените `android:layout_width` и `android:layout_height`
4. **Для изменения текста:** Измените `android:text` или значение в `strings.xml`
5. **Для изменения размера текста:** Измените `android:textSize` (обычно 12sp-24sp)
6. **Для точного позиционирования:** Комбинируйте `margin` и `constraint` параметры
7. **Для выравнивания:** Используйте `gravity` для содержимого, `layout_gravity` для самого элемента

