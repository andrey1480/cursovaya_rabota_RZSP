package randomdrawing.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import randomdrawing.model.CoordinateArea;

/** Проверяет выбор случайных точек для разной кучности. */
class PointSamplerTest {

    private static final CoordinateArea AREA = new CoordinateArea(-20, 80, 5, 45);

    @ParameterizedTest
    @ValueSource(doubles = {0, 0.3, 1})
    void pointsAlwaysLieInsideTheArea(double density) {
        PointSampler sampler = new PointSampler(new Random(7), AREA, density);

        boolean allInside = IntStream.range(0, 5000)
                .mapToObj(i -> sampler.next())
                .allMatch(p -> p.x() >= AREA.xMin() && p.x() <= AREA.xMax()
                        && p.y() >= AREA.yMin() && p.y() <= AREA.yMax());

        assertTrue(allInside);
    }

    @Test
    void sameSeedGivesSamePoints() {
        PointSampler first = new PointSampler(new Random(42), AREA, 0.5);
        PointSampler second = new PointSampler(new Random(42), AREA, 0.5);

        for (int i = 0; i < 100; i++) {
            assertEquals(first.next(), second.next());
        }
    }

    @Test
    void highDensityOccupiesFewerAreaCellsThanZeroDensity() {
        long cellsLow = occupiedCells(0);
        long cellsHigh = occupiedCells(1);

        assertTrue(cellsHigh < cellsLow,
                "при кучности 1 точки должны занимать меньше клеток: "
                        + cellsHigh + " против " + cellsLow);
    }

    /** Делит область на клетки 5 x 5 и считает клетки, в которые попала хотя бы одна точка. */
    private long occupiedCells(double density) {
        PointSampler sampler = new PointSampler(new Random(3), AREA, density);
        return IntStream.range(0, 3000)
                .mapToObj(i -> sampler.next())
                .map(p -> (int) ((p.x() - AREA.xMin()) / 5) + "/" + (int) ((p.y() - AREA.yMin()) / 5))
                .distinct()
                .count();
    }
}
