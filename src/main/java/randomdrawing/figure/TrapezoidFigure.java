package randomdrawing.figure;

import java.util.List;

import javafx.scene.paint.Color;
import randomdrawing.model.Point;

/** Равнобедренная трапеция с горизонтальными основаниями. */
public class TrapezoidFigure extends PolygonFigure {

    /**
     * Создает трапецию.
     *
     * @param color       цвет
     * @param center      центр
     * @param bottomWidth длина нижнего основания
     * @param topWidth    длина верхнего основания
     * @param height      высота
     */
    public TrapezoidFigure(Color color, Point center, double bottomWidth, double topWidth,
                           double height) {
        super(color, vertices(center, bottomWidth, topWidth, height));
    }

    private static List<Point> vertices(Point center, double bottomWidth, double topWidth,
                                        double height) {
        double bottomY = center.y() - height / 2;
        double topY = center.y() + height / 2;
        return List.of(
                new Point(center.x() - bottomWidth / 2, bottomY),
                new Point(center.x() + bottomWidth / 2, bottomY),
                new Point(center.x() + topWidth / 2, topY),
                new Point(center.x() - topWidth / 2, topY));
    }
}
