package randomdrawing.render;

import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import randomdrawing.figure.Figure;
import randomdrawing.model.DrawingParameters;

/** Отрисовывает готовый рисунок: фон, сетку и фигуры. */
public class DrawingRenderer {

    /** Создает отрисовщик. Своего состояния он не хранит. */
    public DrawingRenderer() {
        // инициализация не требуется
    }

    private static final double MARGIN = 40;

    /**
     * Полностью перерисовывает холст.
     *
     * @param gc         графический контекст холста
     * @param width      ширина холста в пикселях
     * @param height     высота холста в пикселях
     * @param parameters параметры рисунка
     * @param figures    фигуры для отрисовки
     */
    public void render(GraphicsContext gc, double width, double height,
                       DrawingParameters parameters, List<Figure> figures) {
        CoordinateTransform transform =
                new CoordinateTransform(parameters.area(), width, height, MARGIN);
        clear(gc, width, height);
        fillPlotBackground(gc, transform);
        new GridRenderer(parameters.area(), parameters.grid(), transform).draw(gc);
        drawFigures(gc, transform, figures);
        drawBorder(gc, transform);
    }

    private void clear(GraphicsContext gc, double width, double height) {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, width, height);
    }

    private void fillPlotBackground(GraphicsContext gc, CoordinateTransform transform) {
        gc.setFill(Color.web("#fcfcfc"));
        gc.fillRect(transform.plotLeft(), transform.plotTop(),
                transform.plotWidth(), transform.plotHeight());
    }

    private void drawFigures(GraphicsContext gc, CoordinateTransform transform,
                             List<Figure> figures) {
        gc.save();
        gc.beginPath();
        gc.rect(transform.plotLeft(), transform.plotTop(),
                transform.plotWidth(), transform.plotHeight());
        gc.clip();
        figures.forEach(figure -> figure.draw(gc, transform));
        gc.restore();
    }

    private void drawBorder(GraphicsContext gc, CoordinateTransform transform) {
        gc.setStroke(Color.web("#333333"));
        gc.setLineWidth(1.5);
        gc.strokeRect(transform.plotLeft(), transform.plotTop(),
                transform.plotWidth(), transform.plotHeight());
    }
}
