package randomdrawing.gui;

import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import randomdrawing.exception.InvalidParametersException;
import randomdrawing.figure.Figure;
import randomdrawing.generator.RandomDrawingGenerator;
import randomdrawing.model.DrawingParameters;
import randomdrawing.render.DrawingRenderer;

/** Главное окно приложения: панель параметров слева, рисунок справа. */
public class MainApp extends Application {

    /** Создает приложение. Окно строится позже, в методе {@link #start(Stage)}. */
    public MainApp() {
        super();
    }

    private static final double CANVAS_WIDTH = 760;
    private static final double CANVAS_HEIGHT = 640;
    private static final double DIALOG_WIDTH = 460;

    private final Canvas canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
    private final ParametersPanel parametersPanel = new ParametersPanel();
    private final RandomDrawingGenerator generator = new RandomDrawingGenerator();
    private final DrawingRenderer renderer = new DrawingRenderer();

    @Override
    public void start(Stage stage) {
        parametersPanel.setOnGenerate(this::generateAndShow);

        BorderPane root = new BorderPane();
        root.setLeft(parametersPanel);
        root.setCenter(new StackPane(canvas));

        stage.setTitle("Генератор случайного рисунка");
        stage.setScene(new Scene(root));
        stage.show();
        generateAndShow();
    }

    private void generateAndShow() {
        try {
            DrawingParameters parameters = parametersPanel.readParameters();
            List<Figure> figures = generator.generate(parameters);
            renderer.render(canvas.getGraphicsContext2D(), CANVAS_WIDTH, CANVAS_HEIGHT,
                    parameters, figures);
        } catch (InvalidParametersException e) {
            showError(e.getMessage());
        } catch (RuntimeException e) {
            showError("Непредвиденная ошибка: " + e.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText("Не удалось построить рисунок");
        alert.getDialogPane().setMinWidth(DIALOG_WIDTH);
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        alert.showAndWait();
    }
}
