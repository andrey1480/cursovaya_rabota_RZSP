package randomdrawing.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import randomdrawing.exception.InvalidParametersException;

/** Проверяет область координат: размеры и отклонение некорректных границ. */
class CoordinateAreaTest {

    @Test
    void sizesAreComputedFromBounds() {
        CoordinateArea area = new CoordinateArea(-100, 100, -50, 25);

        assertEquals(200, area.width());
        assertEquals(75, area.height());
        assertEquals(75, area.minSide());
    }

    @Test
    void minimumEqualToMaximumIsRejected() {
        assertThrows(InvalidParametersException.class, () -> new CoordinateArea(5, 5, 0, 10));
    }

    @Test
    void minimumGreaterThanMaximumIsRejected() {
        assertThrows(InvalidParametersException.class, () -> new CoordinateArea(0, 10, 10, -10));
    }

    @Test
    void nanBoundIsRejected() {
        assertThrows(InvalidParametersException.class,
                () -> new CoordinateArea(Double.NaN, 10, 0, 10));
    }

    @Test
    void infiniteBoundIsRejected() {
        assertThrows(InvalidParametersException.class,
                () -> new CoordinateArea(0, Double.POSITIVE_INFINITY, 0, 10));
    }
}
