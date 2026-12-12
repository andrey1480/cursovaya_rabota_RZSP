package randomdrawing.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import randomdrawing.model.CoordinateArea;

/** Проверяет перевод логических координат в пиксели холста. */
class CoordinateTransformTest {

    private static final double EPS = 1e-9;

    @Test
    void scaleIsLimitedByTheTighterAxis() {
        CoordinateArea area = new CoordinateArea(0, 100, 0, 50);
        CoordinateTransform transform = new CoordinateTransform(area, 700, 500, 50);

        // по ширине влезает 600 / 100 = 6, по высоте 400 / 50 = 8
        assertEquals(6, transform.scale(), EPS);
    }

    @Test
    void areaCenterIsMappedToCanvasCenter() {
        CoordinateArea area = new CoordinateArea(-100, 100, -50, 50);
        CoordinateTransform transform = new CoordinateTransform(area, 800, 600, 40);

        assertEquals(400, transform.toScreenX(0), EPS);
        assertEquals(300, transform.toScreenY(0), EPS);
    }

    @Test
    void verticalAxisIsFlipped() {
        CoordinateArea area = new CoordinateArea(-10, 10, -10, 10);
        CoordinateTransform transform = new CoordinateTransform(area, 400, 400, 20);

        assertTrue(transform.toScreenY(5) < transform.toScreenY(-5));
        assertTrue(transform.toScreenX(5) > transform.toScreenX(-5));
    }

    @Test
    void areaCornersStayInsideTheMargins() {
        CoordinateArea area = new CoordinateArea(-30, 70, 10, 40);
        double margin = 40;
        CoordinateTransform transform = new CoordinateTransform(area, 760, 640, margin);

        double left = transform.toScreenX(area.xMin());
        double right = transform.toScreenX(area.xMax());
        double top = transform.toScreenY(area.yMax());
        double bottom = transform.toScreenY(area.yMin());

        assertTrue(left >= margin - EPS && right <= 760 - margin + EPS);
        assertTrue(top >= margin - EPS && bottom <= 640 - margin + EPS);
    }

    @Test
    void unitsAreSameLengthOnBothAxes() {
        CoordinateArea area = new CoordinateArea(0, 10, 0, 10);
        CoordinateTransform transform = new CoordinateTransform(area, 900, 500, 20);

        double dx = transform.toScreenX(1) - transform.toScreenX(0);
        double dy = transform.toScreenY(0) - transform.toScreenY(1);

        assertEquals(dx, dy, EPS);
    }
}
