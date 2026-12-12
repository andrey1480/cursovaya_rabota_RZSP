# Генератор случайного рисунка (Java 17+, JavaFX)

Входные параметры: количество фигур каждого типа (линия, окружность, прямоугольник,
треугольник, парабола, трапеция), область координат, кучность (0..1), координатная сетка
(вкл/выкл, шаг). Дополнительно можно задать зерно генератора, чтобы получить тот же рисунок повторно.

## Запуск из исходников

Нужны JDK 17+ и JavaFX SDK (https://openjfx.io). Путь к его папке `lib` ниже обозначен `JFX_LIB`.

```
javac -encoding UTF-8 --module-path JFX_LIB --add-modules javafx.controls -d out $(find src -name "*.java")
java --module-path JFX_LIB --add-modules javafx.controls -cp out randomdrawing.Launcher
```

В Windows (PowerShell) список файлов можно получить так:
`javac -encoding UTF-8 --module-path JFX_LIB --add-modules javafx.controls -d out (Get-ChildItem -Recurse src -Filter *.java).FullName`

## Запуск jar-файла из консоли

```
java --module-path JFX_LIB --add-modules javafx.controls -jar RandomDrawing.jar
```

## Тесты (JUnit 5)

Тесты лежат в `src/test/java`. Для запуска без Gradle нужен один файл
`junit-platform-console-standalone-<версия>.jar` (Maven Central, группа `org.junit.platform`).
Команды выполняются из корня проекта (Windows cmd; в Linux/macOS разделитель пути `:` вместо `;`):

```
dir /s /b src\test\*.java > tests.txt
javac -encoding UTF-8 --module-path JFX_LIB --add-modules javafx.controls -cp "RandomDrawing.jar;junit-platform-console-standalone-1.10.2.jar" -d out-test @tests.txt
java --module-path JFX_LIB --add-modules javafx.controls -jar junit-platform-console-standalone-1.10.2.jar execute -cp "RandomDrawing.jar;out-test" --scan-classpath out-test
```

В конце вывода должно быть `40 tests successful`, `0 tests failed`.

## Структура

- `model` - параметры и их проверка (`DrawingParameters`, `CoordinateArea`, `GridSettings`, `FigureType`, `Point`)
- `figure` - фигуры (`LineFigure`, `CircleFigure`, `RectangleFigure`, `TriangleFigure`, `ParabolaFigure`, `TrapezoidFigure`)
- `generator` - случайная генерация (`RandomDrawingGenerator`, `FigureFactory`, `PointSampler` - кучность)
- `render` - отрисовка (`DrawingRenderer`, `GridRenderer`, `CoordinateTransform`)
- `gui` - интерфейс JavaFX (`MainApp`, `ParametersPanel`)
- `Launcher` - точка входа
- `docs` - документация Javadoc (открыть `docs/index.html`)
