# Как добавить логотипы в приложение

## Шаг 1: Подготовка изображений

Вам нужно подготовить 2 изображения:

1. **logo_full.png** - Полный логотип с зеленым фоном, темным овалом и текстом "ЕДОК"
   - Размер: минимум 200x60 пикселей (или больше для лучшего качества)
   - Формат: PNG с прозрачностью (если нужно) или без

2. **logo_oval.png** - Просто зеленый наклоненный овал
   - Размер: минимум 200x200 пикселей (квадратное изображение)
   - Формат: PNG

## Шаг 2: Добавление изображений в Android Studio

### Вариант 1: Через Image Asset Studio (рекомендуется)

1. В Android Studio, в папке `app/src/main/res`:
   - Правой кнопкой на `res` → New → Image Asset
   
2. Для полного логотипа:
   - Icon Type: Launcher Icons (Adaptive and Legacy)
   - Path: выберите ваш `logo_full.png`
   - Name: `logo_full`
   - Нажмите Next → Finish

3. Для овала:
   - Правой кнопкой на `res/drawable` → New → Image Asset
   - Icon Type: Launcher Icons
   - Path: выберите ваш `logo_oval.png`
   - Name: `logo_oval`
   - Нажмите Next → Finish

### Вариант 2: Вручную

1. Скопируйте `logo_full.png` в папки:
   - `app/src/main/res/drawable/logo_full.png`
   - `app/src/main/res/drawable-hdpi/logo_full.png` (уменьшите до 75%)
   - `app/src/main/res/drawable-xhdpi/logo_full.png` (уменьшите до 50%)
   - `app/src/main/res/drawable-xxhdpi/logo_full.png` (оригинальный размер)
   - `app/src/main/res/drawable-xxxhdpi/logo_full.png` (увеличьте до 150%)

2. Скопируйте `logo_oval.png` в те же папки с именем `logo_oval.png`

## Шаг 3: Обновление layout

После добавления изображений, layout уже настроен на использование:
- `@drawable/logo_full` для верхнего логотипа
- `@drawable/logo_oval` для овала над полями ввода

## Альтернатива: Использование существующих drawable

Если у вас нет изображений, можно использовать текущие векторные drawable, но они могут не выглядеть точно как ваш дизайн.










