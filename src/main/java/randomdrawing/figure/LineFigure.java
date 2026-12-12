package randomdrawing.figure;

import java.util.List;

import javafx.scene.paint.Color;
import randomdrawing.model.Point;

/** Отрезок прямой. */
public class LineFigure extends PolylineFigure {

    /**
     * Создает отрезок.
     *
     * @param color цвет
     * @param start начало
     * @param end   конец
     */
    public LineFigure(Color color, Point start, Point end) {
        super(color, List.of(start, end));
    }
}
