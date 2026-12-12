package randomdrawing.figure;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import randomdrawing.model.Point;
import randomdrawing.render.CoordinateTransform;

/** Окружность. */
public class CircleFigure extends AbstractFigure {

    private final Point center;
    private final double radius;

    /**
     * Создает окружность.
     *
     * @param color  цвет
     * @param center центр
     * @param radius радиус в логических единицах
     */
    public CircleFigure(Color color, Point center, double radius) {
        super(color);
        this.center = center;
        this.radius = radius;
    }

    @Override
    public void draw(GraphicsContext gc, CoordinateTransform transform) {
        applyStyle(gc);
        double pixelRadius = radius * transform.scale();
        double left = transform.toScreenX(center.x()) - pixelRadius;
        double top = transform.toScreenY(center.y()) - pixelRadius;
        gc.fillOval(left, top, 2 * pixelRadius, 2 * pixelRadius);
        gc.strokeOval(left, top, 2 * pixelRadius, 2 * pixelRadius);
    }
}
