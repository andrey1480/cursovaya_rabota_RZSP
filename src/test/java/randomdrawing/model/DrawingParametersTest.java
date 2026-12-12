package randomdrawing.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EnumMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import randomdrawing.exception.InvalidParametersException;

/** Проверяет полный набор входных параметров и его ограничения. */
class DrawingParametersTest {

    private static final CoordinateArea AREA = new CoordinateArea(-100, 100, -100, 100);
    private static final GridSettings GRID = new GridSettings(true, 20);

    private static DrawingParameters create(Map<FigureType, Integer> counts, double density,
                                            GridSettings grid) {
        return new DrawingParameters(counts, AREA, density, grid, null);
    }

    @Test
    void totalCountIsSumOfAllTypes() {
        DrawingParameters parameters = create(
                Map.of(FigureType.LINE, 3, FigureType.CIRCLE, 4, FigureType.PARABOLA, 5), 0.3, GRID);

        assertEquals(12, parameters.totalCount());
    }

    @Test
    void emptyCountsAreAllowed() {
        assertEquals(0, create(Map.of(), 0.5, GRID).totalCount());
    }

    @Test
    void negativeCountIsRejected() {
        assertThrows(InvalidParametersException.class,
                () -> create(Map.of(FigureType.LINE, -1), 0.3, GRID));
    }

    @Test
    void limitOfFiguresIsAccepted() {
        assertDoesNotThrow(() -> create(
                Map.of(FigureType.LINE, DrawingParameters.MAX_FIGURES), 0.3, GRID));
    }

    @Test
    void tooManyFiguresAreRejected() {
        assertThrows(InvalidParametersException.class, () -> create(
                Map.of(FigureType.LINE, DrawingParameters.MAX_FIGURES, FigureType.CIRCLE, 1),
                0.3, GRID));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.1, 1.1, Double.NaN})
    void densityOutOfRangeIsRejected(double density) {
        assertThrows(InvalidParametersException.class, () -> create(Map.of(), density, GRID));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, 1})
    void densityBoundsAreAccepted(double density) {
        assertDoesNotThrow(() -> create(Map.of(), density, GRID));
    }

    @Test
    void tooSmallGridStepIsRejected() {
        assertThrows(InvalidParametersException.class,
                () -> create(Map.of(), 0.3, new GridSettings(true, 0.1)));
    }

    @Test
    void smallStepIsAcceptedWhenGridIsDisabled() {
        assertDoesNotThrow(() -> create(Map.of(), 0.3, new GridSettings(false, 0.1)));
    }

    @Test
    void countsAreCopiedAndCannotBeChangedLater() {
        Map<FigureType, Integer> source = new EnumMap<>(FigureType.class);
        source.put(FigureType.LINE, 2);
        DrawingParameters parameters = create(source, 0.3, GRID);

        source.put(FigureType.LINE, 100);

        assertEquals(2, parameters.totalCount());
        assertThrows(UnsupportedOperationException.class,
                () -> parameters.counts().put(FigureType.CIRCLE, 1));
    }
}
