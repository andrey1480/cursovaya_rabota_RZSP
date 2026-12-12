package randomdrawing.gui;

import java.util.EnumMap;
import java.util.Map;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import randomdrawing.exception.InvalidParametersException;
import randomdrawing.model.CoordinateArea;
import randomdrawing.model.DrawingParameters;
import randomdrawing.model.FigureType;
import randomdrawing.model.GridSettings;

/** Панель ввода параметров рисунка. */
public class ParametersPanel extends VBox {

    private static final String DEFAULT_COUNT = "10";

    private final Map<FigureType, TextField> countFields = new EnumMap<>(FigureType.class);
    private final TextField xMinField = new TextField("-100");
    private final TextField xMaxField = new TextField("100");
    private final TextField yMinField = new TextField("-100");
    private final TextField yMaxField = new TextField("100");
    private final Slider densitySlider = new Slider(0, 1, 0.3);
    private final CheckBox gridCheckBox = new CheckBox("Показывать сетку");
    private final TextField gridStepField = new TextField("20");
    private final TextField seedField = new TextField();
    private final Button generateButton = new Button("Сгенерировать");

    /** Создает панель со значениями по умолчанию. */
    public ParametersPanel() {
        super(10);
        setPadding(new Insets(12));
        setPrefWidth(270);
        gridCheckBox.setSelected(true);
        getChildren().addAll(
                createCountsSection(),
                createAreaSection(),
                createDensitySection(),
                createGridSection(),
                createSeedSection(),
                generateButton);
        generateButton.setMaxWidth(Double.MAX_VALUE);
        generateButton.setDefaultButton(true);
    }

    /**
     * Задает действие при нажатии кнопки генерации.
     *
     * @param action обработчик нажатия
     */
    public void setOnGenerate(Runnable action) {
        generateButton.setOnAction(event -> action.run());
    }

    /**
     * Считывает и проверяет значения всех полей.
     *
     * @return корректные параметры рисунка
     * @throws InvalidParametersException если какое-то поле заполнено неверно
     */
    public DrawingParameters readParameters() {
        CoordinateArea area = new CoordinateArea(
                readDouble(xMinField, "X мин"), readDouble(xMaxField, "X макс"),
                readDouble(yMinField, "Y мин"), readDouble(yMaxField, "Y макс"));
        GridSettings grid = new GridSettings(gridCheckBox.isSelected(),
                gridCheckBox.isSelected() ? readDouble(gridStepField, "Шаг сетки") : 1);
        return new DrawingParameters(readCounts(), area, densitySlider.getValue(), grid, readSeed());
    }

    private Map<FigureType, Integer> readCounts() {
        Map<FigureType, Integer> counts = new EnumMap<>(FigureType.class);
        countFields.forEach((type, field) -> counts.put(type, readInt(field, type.getLabel())));
        return counts;
    }

    private Long readSeed() {
        String text = seedField.getText().trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Зерно должно быть целым числом или пустым");
        }
    }

    private double readDouble(TextField field, String name) {
        try {
            return Double.parseDouble(field.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Поле «" + name + "» должно быть числом");
        }
    }

    private int readInt(TextField field, String name) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Количество «" + name + "» должно быть целым числом");
        }
    }

    private VBox createCountsSection() {
        GridPane grid = createGrid();
        int row = 0;
        for (FigureType type : FigureType.values()) {
            TextField field = new TextField(DEFAULT_COUNT);
            countFields.put(type, field);
            addRow(grid, row++, type.getLabel(), field);
        }
        return section("Количество фигур", grid);
    }

    private VBox createAreaSection() {
        GridPane grid = createGrid();
        addRow(grid, 0, "X мин", xMinField);
        addRow(grid, 1, "X макс", xMaxField);
        addRow(grid, 2, "Y мин", yMinField);
        addRow(grid, 3, "Y макс", yMaxField);
        return section("Область координат", grid);
    }

    private VBox createDensitySection() {
        Label value = new Label();
        value.textProperty().bind(densitySlider.valueProperty().asString("%.2f"));
        densitySlider.setMajorTickUnit(0.25);
        densitySlider.setShowTickMarks(true);
        return section("Кучность (0 .. 1)", densitySlider, value);
    }

    private VBox createGridSection() {
        GridPane grid = createGrid();
        addRow(grid, 0, "Шаг", gridStepField);
        gridStepField.disableProperty().bind(gridCheckBox.selectedProperty().not());
        return section("Координатная сетка", gridCheckBox, grid);
    }

    private VBox createSeedSection() {
        seedField.setPromptText("пусто = случайно");
        return section("Зерно (для повторяемости)", seedField);
    }

    private VBox section(String title, javafx.scene.Node... content) {
        Label header = new Label(title);
        header.setStyle("-fx-font-weight: bold;");
        VBox box = new VBox(4, header);
        box.getChildren().addAll(content);
        return box;
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(4);
        return grid;
    }

    private void addRow(GridPane grid, int row, String label, TextField field) {
        field.setPrefColumnCount(8);
        grid.add(new Label(label), 0, row);
        grid.add(field, 1, row);
    }
}
