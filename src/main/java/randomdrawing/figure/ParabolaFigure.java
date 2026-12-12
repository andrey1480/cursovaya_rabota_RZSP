package randomdrawing.figure;

import java.util.List;
import java.util.stream.IntStream;

import javafx.scene.paint.Color;
import randomdrawing.model.Point;

/** Дуга параболы y = vertex.y + a * (x - vertex.x)^2, нарисованная ломаной. */
public class ParabolaFigure extends PolylineFigure {

    private static final int SEGMENTS = 60;

    /**
     * Создает параболу.
     *
     * @param color     цвет
     * @param vertex    вершина параболы
     * @param halfWidth расстояние от вершины до края дуги по оси x
     * @param a         коэффициент при квадрате (знак задает направление ветвей)
     */
    public ParabolaFigure(Color color, Point vertex, double halfWidth, double a) {
        super(color, sample(vertex, halfWidth, a));
    }

    private static List<Point> sample(Point vertex, double halfWidth, double a) {
        return IntStream.rangeClosed(0, SEGMENTS)
                .mapToObj(i -> {
                    double dx = -halfWidth + 2 * halfWidth * i / SEGMENTS;
                    return new Point(vertex.x() + dx, vertex.y() + a * dx * dx);
                })
                .toList();
    }
}
