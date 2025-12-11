# Где добавить margin параметры для плашек

## 📍 Текущее состояние

Сейчас в плашках нутриентов есть только:
```xml
android:layout_marginEnd="2dp"
```

## ✅ Где добавить остальные margin параметры

Добавьте их **после** `android:layout_marginEnd`, **перед** `app:cardCornerRadius`:

### Пример для плашки Белка (строка ~259):

**БЫЛО:**
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginEnd="2dp"
    app:cardCornerRadius="12dp"
    ...>
```

**СТАНЕТ (с добавленными margin):**
```xml
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginStart="0dp"      ← ДОБАВЬТЕ ЭТО (отступ слева)
    android:layout_marginEnd="2dp"        ← УЖЕ ЕСТЬ (отступ справа)
    android:layout_marginTop="0dp"        ← ДОБАВЬТЕ ЭТО (отступ сверху)
    android:layout_marginBottom="0dp"     ← ДОБАВЬТЕ ЭТО (отступ снизу)
    app:cardCornerRadius="12dp"
    ...>
```

## 📝 Полный список margin параметров:

```xml
android:layout_marginStart="0dp"     ← ОТСТУП СЛЕВА (сдвигает вправо)
android:layout_marginEnd="2dp"       ← ОТСТУП СПРАВА (сдвигает влево)
android:layout_marginTop="0dp"       ← ОТСТУП СВЕРХУ (сдвигает вниз)
android:layout_marginBottom="0dp"    ← ОТСТУП СНИЗУ (сдвигает вверх)
```

## 🎯 Где находятся плашки:

1. **Белок (Protein)**: строка ~259
2. **Углеводы (Carbohydrates)**: строка ~331
3. **Жиры (Fats)**: строка ~403

## 💡 Важно:

- Если параметр не указан, он равен `0dp` (по умолчанию)
- Вы можете добавлять только те параметры, которые нужны
- Порядок параметров не важен, но лучше группировать margin вместе

## 📌 Пример использования:

```xml
<!-- Сдвинуть плашку вправо на 20dp и вниз на 10dp -->
<androidx.cardview.widget.CardView
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginStart="20dp"    ← Сдвиг вправо
    android:layout_marginTop="10dp"      ← Сдвиг вниз
    android:layout_marginEnd="2dp"       ← Отступ справа (между карточками)
    ...>
```








