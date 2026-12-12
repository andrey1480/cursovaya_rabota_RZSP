package randomdrawing.figure;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Общая часть всех фигур: цвет и настройка стиля контура и заливки. */
public abstract class AbstractFigure implements Figure {

    private static final double LINE_WIDTH = 2.0;
    private static final double FILL_OPACITY = 0.25;

    private final Color color;

    /**
     * Создает фигуру заданного цвета.
     *
     * @param color цвет контура
     */
    protected AbstractFigure(Color color) {
        this.color = color;
    }

    /**
     * Включает цвет контура, полупрозрачную заливку и толщину линии.
     *
     * @param gc графический контекст холста
     */
    protected void applyStyle(GraphicsContext gc) {
        gc.setStroke(color);
        gc.setFill(color.deriveColor(0, 1, 1, FILL_OPACITY));
        gc.setLineWidth(LINE_WIDTH);
    }
}
