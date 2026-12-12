package randomdrawing.model;

import java.util.stream.DoubleStream;

import randomdrawing.exception.InvalidParametersException;

/**
 * Прямоугольная область координат, в которой строится рисунок.
 *
 * @param xMin левая граница
 * @param xMax правая граница
 * @param yMin нижняя граница
 * @param yMax верхняя граница
 */
public record CoordinateArea(double xMin, double xMax, double yMin, double yMax) {

    /** Проверяет, что границы конечны и минимум меньше максимума. */
    public CoordinateArea {
        if (!DoubleStream.of(xMin, xMax, yMin, yMax).allMatch(Double::isFinite)) {
            throw new InvalidParametersException("Границы области должны быть конечными числами");
        }
        if (xMin >= xMax || yMin >= yMax) {
            throw new InvalidParametersException(
                    "Минимум области должен быть строго меньше максимума по обеим осям");
        }
    }

    /**
     * Ширина области.
     *
     * @return xMax - xMin
     */
    public double width() {
        return xMax - xMin;
    }

    /**
     * Высота области.
     *
     * @return yMax - yMin
     */
    public double height() {
        return yMax - yMin;
    }

    /**
     * Длина меньшей стороны области, от нее зависят размеры фигур.
     *
     * @return минимум из ширины и высоты
     */
    public double minSide() {
        return Math.min(width(), height());
    }
}
