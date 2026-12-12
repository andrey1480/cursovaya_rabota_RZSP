package randomdrawing.figure;

import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import randomdrawing.model.Point;
import randomdrawing.render.CoordinateTransform;

/** Незамкнутая ломаная. Основа для линии и параболы. */
public class PolylineFigure extends AbstractFigure {

    private final List<Point> points;

    /**
     * Создает ломаную по точкам.
     *
     * @param color  цвет
     * @param points вершины ломаной
     */
    protected PolylineFigure(Color color, List<Point> points) {
        super(color);
        this.points = List.copyOf(points);
    }

    @Override
    public void draw(GraphicsContext gc, CoordinateTransform transform) {
        applyStyle(gc);
        gc.strokePolyline(transform.screenXs(points), transform.screenYs(points), points.size());
    }
}
