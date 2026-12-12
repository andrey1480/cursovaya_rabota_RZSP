package randomdrawing.figure;

import javafx.scene.canvas.GraphicsContext;
import randomdrawing.render.CoordinateTransform;

/** Базовая фигура, которую можно нарисовать на холсте. */
public interface Figure {

    /**
     * Рисует фигуру на холсте.
     *
     * @param gc        графический контекст холста
     * @param transform перевод логических координат в пиксели
     */
    void draw(GraphicsContext gc, CoordinateTransform transform);
}
