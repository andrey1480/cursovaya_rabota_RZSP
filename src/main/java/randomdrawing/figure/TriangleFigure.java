package randomdrawing.figure;

import java.util.List;

import javafx.scene.paint.Color;
import randomdrawing.model.Point;

/** Треугольник по трем вершинам. */
public class TriangleFigure extends PolygonFigure {

    /**
     * Создает треугольник.
     *
     * @param color цвет
     * @param a     первая вершина
     * @param b     вторая вершина
     * @param c     третья вершина
     */
    public TriangleFigure(Color color, Point a, Point b, Point c) {
        super(color, List.of(a, b, c));
    }
}
