package randomdrawing.generator;

import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import randomdrawing.model.CoordinateArea;
import randomdrawing.model.Point;

/**
 * Выбирает случайные центры фигур с учетом кучности.
 * При кучности 0 точки распределены равномерно по всей области.
 * С ростом кучности все больше точек попадает в несколько скоплений.
 */
public class PointSampler {

    private static final int CLUSTER_COUNT = 3;
    private static final double MAX_SPREAD = 0.20;
    private static final double MIN_SPREAD = 0.04;

    private final Random random;
    private final CoordinateArea area;
    private final double density;
    private final List<Point> clusterCenters;

    /**
     * Создает генератор точек.
     *
     * @param random  источник случайных чисел
     * @param area    область, в которой должны лежать точки
     * @param density кучность от 0 до 1
     */
    public PointSampler(Random random, CoordinateArea area, double density) {
        this.random = random;
        this.area = area;
        this.density = density;
        this.clusterCenters = Stream.generate(this::uniformPoint).limit(CLUSTER_COUNT).toList();
    }

    /**
     * Возвращает следующую случайную точку внутри области.
     *
     * @return точка равномерно или вблизи одного из скоплений
     */
    public Point next() {
        if (random.nextDouble() < density) {
            return clusteredPoint();
        }
        return uniformPoint();
    }

    private Point uniformPoint() {
        return new Point(
                area.xMin() + random.nextDouble() * area.width(),
                area.yMin() + random.nextDouble() * area.height());
    }

    private Point clusteredPoint() {
        Point center = clusterCenters.get(random.nextInt(CLUSTER_COUNT));
        double spread = MAX_SPREAD - (MAX_SPREAD - MIN_SPREAD) * density;
        double x = center.x() + random.nextGaussian() * spread * area.width();
        double y = center.y() + random.nextGaussian() * spread * area.height();
        return new Point(clamp(x, area.xMin(), area.xMax()), clamp(y, area.yMin(), area.yMax()));
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
