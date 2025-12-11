# Как настроить расположение элементов на странице авторизации

## Файл: `app/src/main/res/layout/activity_login.xml`

### Основные параметры для изменения расположения:

#### 1. **Логотип (ivLogo)**
```xml
android:layout_marginTop="80dp"  <!-- Отступ сверху - уменьшите для поднятия выше -->
android:layout_width="160dp"     <!-- Ширина логотипа -->
```
**Что менять:**
- `layout_marginTop` - отступ от верха экрана (уменьшите для поднятия выше)
- `layout_width` - размер логотипа

#### 2. **Поле Email (tilEmail)**
```xml
android:layout_marginTop="48dp"  <!-- Отступ от логотипа -->
```
**Что менять:**
- `layout_marginTop` - расстояние между логотипом и полем Email (уменьшите для сближения)

#### 3. **Поле Password (tilPassword)**
```xml
android:layout_marginTop="16dp"  <!-- Отступ от поля Email -->
```
**Что менять:**
- `layout_marginTop` - расстояние между полями Email и Password

#### 4. **Ссылка "Забыли пароль?" (tvForgotPassword)**
```xml
android:layout_marginTop="12dp"  <!-- Отступ от поля Password -->
```
**Что менять:**
- `layout_marginTop` - расстояние от поля Password до ссылки

#### 5. **Кнопка "Войти" (btnLogin)**
```xml
android:layout_marginTop="32dp"  <!-- Отступ от ссылки "Забыли пароль?" -->
android:layout_height="56dp"     <!-- Высота кнопки -->
```
**Что менять:**
- `layout_marginTop` - расстояние от ссылки до кнопки
- `layout_height` - высота кнопки

#### 6. **Ссылка регистрации (llRegistration)**
```xml
android:layout_marginTop="24dp"  <!-- Отступ от кнопки -->
```
**Что менять:**
- `layout_marginTop` - расстояние от кнопки до ссылки регистрации

### Общие параметры для всех элементов:

```xml
app:layout_constraintStart_toStartOf="parent"  <!-- Выравнивание слева -->
app:layout_constraintEnd_toEndOf="parent"     <!-- Выравнивание справа -->
```
Эти параметры центрируют элементы по горизонтали.

### Padding контейнера:
```xml
android:padding="24dp"  <!-- Отступы от краев экрана для всех элементов -->
```
**Что менять:**
- Уменьшите для более широких полей
- Увеличьте для более узких полей

## Примеры изменений:

### Сделать элементы ближе друг к другу:
- Уменьшите все `layout_marginTop` значения (например, 48dp → 32dp, 16dp → 12dp)

### Поднять все элементы выше:
- Уменьшите `layout_marginTop` у логотипа (80dp → 60dp)
- Уменьшите остальные отступы

### Опустить элементы ниже:
- Увеличьте `layout_marginTop` у логотипа (80dp → 100dp)










