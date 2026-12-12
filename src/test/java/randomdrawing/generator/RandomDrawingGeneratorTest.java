package randomdrawing.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import randomdrawing.figure.CircleFigure;
import randomdrawing.figure.Figure;
import randomdrawing.figure.LineFigure;
import randomdrawing.figure.ParabolaFigure;
import randomdrawing.figure.RectangleFigure;
import randomdrawing.figure.TrapezoidFigure;
import randomdrawing.figure.TriangleFigure;
import randomdrawing.model.CoordinateArea;
import randomdrawing.model.DrawingParameters;
import randomdrawing.model.FigureType;
import randomdrawing.model.GridSettings;

/** Проверяет генератор: количество, типы фигур и воспроизводимость по зерну. */
class RandomDrawingGeneratorTest {

    private final RandomDrawingGenerator generator = new RandomDrawingGenerator();

    private static DrawingParameters parameters(Map<FigureType, Integer> counts, Long seed) {
        return new DrawingParameters(counts, new CoordinateArea(-100, 100, -100, 100), 0.3,
                new GridSettings(true, 20), seed);
    }

    private static Map<FigureType, Integer> allTypes(int each) {
        Map<FigureType, Integer> counts = new EnumMap<>(FigureType.class);
        for (FigureType type : FigureType.values()) {
            counts.put(type, each);
        }
        return counts;
    }

    private static List<String> classNames(List<Figure> figures) {
        return figures.stream().map(f -> f.getClass().getSimpleName()).toList();
    }

    @Test
    void numberOfFiguresMatchesTheParameters() {
        List<Figure> figures = generator.generate(parameters(allTypes(4), 1L));

        assertEquals(24, figures.size());
    }

    @Test
    void everyTypeIsCreatedInRequestedAmount() {
        Map<FigureType, Integer> counts = Map.of(
                FigureType.LINE, 1, FigureType.CIRCLE, 2, FigureType.RECTANGLE, 3,
                FigureType.TRIANGLE, 4, FigureType.PARABOLA, 5, FigureType.TRAPEZOID, 6);

        Map<Class<?>, Long> byClass = generator.generate(parameters(counts, 5L)).stream()
                .collect(Collectors.groupingBy(Object::getClass, Collectors.counting()));

        assertEquals(1L, byClass.get(LineFigure.class));
        assertEquals(2L, byClass.get(CircleFigure.class));
        assertEquals(3L, byClass.get(RectangleFigure.class));
        assertEquals(4L, byClass.get(TriangleFigure.class));
        assertEquals(5L, byClass.get(ParabolaFigure.class));
        assertEquals(6L, byClass.get(TrapezoidFigure.class));
    }

    @Test
    void zeroCountsGiveEmptyDrawing() {
        assertTrue(generator.generate(parameters(Map.of(), null)).isEmpty());
        assertTrue(generator.generate(parameters(allTypes(0), 9L)).isEmpty());
    }

    @Test
    void sameSeedGivesSameDrawing() {
        List<Figure> first = generator.generate(parameters(allTypes(10), 123L));
        List<Figure> second = generator.generate(parameters(allTypes(10), 123L));

        assertEquals(classNames(first), classNames(second));
    }

    @Test
    void differentSeedsGiveDifferentOrder() {
        List<Figure> first = generator.generate(parameters(allTypes(10), 1L));
        List<Figure> second = generator.generate(parameters(allTypes(10), 2L));

        assertTrue(!classNames(first).equals(classNames(second)));
    }

    @Test
    void maximumNumberOfFiguresIsGenerated() {
        Map<FigureType, Integer> counts = Map.of(FigureType.LINE, DrawingParameters.MAX_FIGURES);

        assertEquals(DrawingParameters.MAX_FIGURES, generator.generate(parameters(counts, 1L)).size());
    }
}
