# Настройка Splash Screen

## Что сделано:

1. ✅ Создан `SplashActivity` - экран загрузки приложения
2. ✅ Создан layout `activity_splash.xml` с местом для логотипа
3. ✅ Обновлен `AndroidManifest.xml` - Splash Screen теперь первый экран
4. ✅ Splash Screen автоматически переходит на LoginActivity через 2 секунды

## Как добавить логотип на Splash Screen:

1. Подготовьте изображение `splash_logo.png`
   - Рекомендуемый размер: 200x200 пикселей или больше (квадратное)
   - Формат: PNG

2. Скопируйте файл в папку:
   ```
   D:\Kotlin Edok\app\src\main\res\drawable\splash_logo.png
   ```

3. В Android Studio:
   - File → Sync Project with Gradle Files
   - Build → Rebuild Project

4. Логотип автоматически отобразится на экране загрузки

## Настройка времени показа:

Если хотите изменить время показа Splash Screen, откройте:
`app/src/main/java/com/nutritionhelper/ui/splash/SplashActivity.kt`

Измените значение `2000` (миллисекунды) на нужное:
- 1000 = 1 секунда
- 2000 = 2 секунды
- 3000 = 3 секунды

## Примечание:

Если файл `splash_logo.png` не найден, будет показан placeholder. Добавьте изображение, и оно автоматически заменит placeholder.










