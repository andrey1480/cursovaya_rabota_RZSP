package randomdrawing.generator;

import java.util.Random;

import javafx.scene.paint.Color;
import randomdrawing.figure.CircleFigure;
import randomdrawing.figure.Figure;
import randomdrawing.figure.LineFigure;
import randomdrawing.figure.ParabolaFigure;
import randomdrawing.figure.RectangleFigure;
import randomdrawing.figure.TrapezoidFigure;
import randomdrawing.figure.TriangleFigure;
import randomdrawing.model.CoordinateArea;
import randomdrawing.model.FigureType;
import randomdrawing.model.Point;

/** Создает фигуры заданного типа со случайными размерами, положением и цветом. */
public class FigureFactory {

    private static final double MIN_SIZE_RATIO = 0.04;
    private static final double MAX_SIZE_RATIO = 0.25;

    private final Random random;
    private final PointSampler sampler;
    private final double minSize;
    private final double maxSize;

    /**
     * Создает фабрику для области координат.
     *
     * @param random  источник случайных чисел
     * @param sampler выбор положения фигур
     * @param area    область, от размеров которой зависят размеры фигур
     */
    public FigureFactory(Random random, PointSampler sampler, CoordinateArea area) {
        this.random = random;
        this.sampler = sampler;
        this.minSize = area.minSide() * MIN_SIZE_RATIO;
        this.maxSize = area.minSide() * MAX_SIZE_RATIO;
    }

    /**
     * Создает случайную фигуру нужного типа.
     *
     * @param type тип фигуры
     * @return новая фигура
     */
    public Figure create(FigureType type) {
        return switch (type) {
            case LINE -> createLine();
            case CIRCLE -> createCircle();
            case RECTANGLE -> createRectangle();
            case TRIANGLE -> createTriangle();
            case PARABOLA -> createParabola();
            case TRAPEZOID -> createTrapezoid();
        };
    }

    private Figure createLine() {
        Point start = sampler.next();
        double angle = random.nextDouble() * 2 * Math.PI;
        double length = randomSize();
        Point end = new Point(start.x() + length * Math.cos(angle),
                start.y() + length * Math.sin(angle));
        return new LineFigure(randomColor(), start, end);
    }

    private Figure createCircle() {
        return new CircleFigure(randomColor(), sampler.next(), randomSize() / 2);
    }

    private Figure createRectangle() {
        return new RectangleFigure(randomColor(), sampler.next(), randomSize(), randomSize());
    }

    private Figure createTriangle() {
        Point center = sampler.next();
        return new TriangleFigure(randomColor(), around(center), around(center), around(center));
    }

    private Figure createParabola() {
        double halfWidth = randomSize() / 2;
        double height = randomSize();
        double direction = random.nextBoolean() ? 1 : -1;
        double a = direction * height / (halfWidth * halfWidth);
        return new ParabolaFigure(randomColor(), sampler.next(), halfWidth, a);
    }

    private Figure createTrapezoid() {
        double bottom = randomSize();
        double top = bottom * (0.3 + 0.5 * random.nextDouble());
        return new TrapezoidFigure(randomColor(), sampler.next(), bottom, top, randomSize());
    }

    private double randomSize() {
        return minSize + random.nextDouble() * (maxSize - minSize);
    }

    private Point around(Point center) {
        double radius = randomSize() / 2;
        return new Point(center.x() + (random.nextDouble() * 2 - 1) * radius,
                center.y() + (random.nextDouble() * 2 - 1) * radius);
    }

    private Color randomColor() {
        return Color.hsb(random.nextDouble() * 360, 0.6 + 0.4 * random.nextDouble(),
                0.55 + 0.35 * random.nextDouble());
    }
}
