package randomdrawing.figure;

import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import randomdrawing.model.Point;
import randomdrawing.render.CoordinateTransform;

/** Замкнутый многоугольник. Основа для прямоугольника, треугольника и трапеции. */
public class PolygonFigure extends AbstractFigure {

    private final List<Point> vertices;

    /**
     * Создает многоугольник по вершинам.
     *
     * @param color    цвет
     * @param vertices вершины в порядке обхода
     */
    protected PolygonFigure(Color color, List<Point> vertices) {
        super(color);
        this.vertices = List.copyOf(vertices);
    }

    @Override
    public void draw(GraphicsContext gc, CoordinateTransform transform) {
        applyStyle(gc);
        double[] xs = transform.screenXs(vertices);
        double[] ys = transform.screenYs(vertices);
        gc.fillPolygon(xs, ys, vertices.size());
        gc.strokePolygon(xs, ys, vertices.size());
    }
}
