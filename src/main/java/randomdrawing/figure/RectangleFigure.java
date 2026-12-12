package randomdrawing.figure;

import java.util.List;

import javafx.scene.paint.Color;
import randomdrawing.model.Point;

/** Прямоугольник со сторонами, параллельными осям. */
public class RectangleFigure extends PolygonFigure {

    /**
     * Создает прямоугольник.
     *
     * @param color  цвет
     * @param center центр
     * @param width  ширина
     * @param height высота
     */
    public RectangleFigure(Color color, Point center, double width, double height) {
        super(color, corners(center, width, height));
    }

    private static List<Point> corners(Point center, double width, double height) {
        double halfW = width / 2;
        double halfH = height / 2;
        return List.of(
                new Point(center.x() - halfW, center.y() - halfH),
                new Point(center.x() + halfW, center.y() - halfH),
                new Point(center.x() + halfW, center.y() + halfH),
                new Point(center.x() - halfW, center.y() + halfH));
    }
}
