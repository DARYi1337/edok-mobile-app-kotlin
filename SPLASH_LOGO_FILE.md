# Файл для логотипа при загрузке приложения

## Основной файл: `app/src/main/res/drawable/splash_background.xml`

Этот файл отвечает за отображение логотипа при загрузке приложения (splash screen).

### Текущая структура:
```xml
<layer-list>
    <!-- Белый фон -->
    <item>
        <color android:color="@color/white" />
    </item>
    
    <!-- Логотип по центру -->
    <item>
        <bitmap
            android:gravity="center"
            android:src="@drawable/logo_splash" />
    </item>
</layer-list>
```

### Что менять:

1. **Заменить логотип:**
   - Добавьте файл `logo_splash.png` в папку `app/src/main/res/drawable/`
   - Файл автоматически заменит текущий логотип

2. **Изменить размер логотипа:**
   - Добавьте параметры `android:width` и `android:height` в `<item>`:
   ```xml
   <item
       android:width="200dp"
       android:height="200dp">
       <bitmap
           android:gravity="center"
           android:src="@drawable/logo_splash" />
   </item>
   ```

3. **Изменить цвет фона:**
   - Измените `@color/white` на другой цвет в первом `<item>`

4. **Изменить позицию логотипа:**
   - `android:gravity="center"` - по центру
   - `android:gravity="center|top"` - сверху по центру
   - `android:gravity="center|bottom"` - снизу по центру

## Где находится файл:
```
D:\Kotlin Edok\app\src\main\res\drawable\splash_background.xml
```

## Где добавить PNG логотип:
```
D:\Kotlin Edok\app\src\main\res\drawable\logo_splash.png
```

## Важно:
- Если файл `logo_splash.png` существует, он автоматически используется
- Если файла нет, будет использован placeholder (зеленый овал)
- После добавления PNG файла, пересоберите проект: Build → Rebuild Project










