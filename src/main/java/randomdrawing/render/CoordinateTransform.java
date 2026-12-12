package randomdrawing.render;

import java.util.List;

import randomdrawing.model.CoordinateArea;
import randomdrawing.model.Point;

/**
 * Перевод логических координат рисунка в пиксели холста.
 * Масштаб одинаковый по обеим осям, поэтому окружности остаются круглыми.
 */
public class CoordinateTransform {

    private final CoordinateArea area;
    private final double scale;
    private final double offsetX;
    private final double offsetY;

    /**
     * Подбирает масштаб и отступы так, чтобы область поместилась в холст.
     *
     * @param area         область координат
     * @param canvasWidth  ширина холста в пикселях
     * @param canvasHeight высота холста в пикселях
     * @param margin       поля вокруг области в пикселях
     */
    public CoordinateTransform(CoordinateArea area, double canvasWidth, double canvasHeight,
                               double margin) {
        this.area = area;
        double availableWidth = canvasWidth - 2 * margin;
        double availableHeight = canvasHeight - 2 * margin;
        this.scale = Math.min(availableWidth / area.width(), availableHeight / area.height());
        this.offsetX = (canvasWidth - area.width() * scale) / 2;
        this.offsetY = (canvasHeight - area.height() * scale) / 2;
    }

    /**
     * Переводит координату x в пиксели.
     *
     * @param x логическая координата
     * @return пиксельная координата по горизонтали
     */
    public double toScreenX(double x) {
        return offsetX + (x - area.xMin()) * scale;
    }

    /**
     * Переводит координату y в пиксели (ось y направлена вверх).
     *
     * @param y логическая координата
     * @return пиксельная координата по вертикали
     */
    public double toScreenY(double y) {
        return offsetY + (area.yMax() - y) * scale;
    }

    /**
     * Масштаб: сколько пикселей в одной логической единице.
     *
     * @return число пикселей на единицу
     */
    public double scale() {
        return scale;
    }

    /**
     * Левый край области на холсте.
     *
     * @return пиксельная координата
     */
    public double plotLeft() {
        return offsetX;
    }

    /**
     * Верхний край области на холсте.
     *
     * @return пиксельная координата
     */
    public double plotTop() {
        return offsetY;
    }

    /**
     * Ширина области на холсте.
     *
     * @return ширина в пикселях
     */
    public double plotWidth() {
        return area.width() * scale;
    }

    /**
     * Высота области на холсте.
     *
     * @return высота в пикселях
     */
    public double plotHeight() {
        return area.height() * scale;
    }

    /**
     * Пиксельные координаты x для списка точек.
     *
     * @param points точки в логических координатах
     * @return массив координат по горизонтали
     */
    public double[] screenXs(List<Point> points) {
        return points.stream().mapToDouble(p -> toScreenX(p.x())).toArray();
    }

    /**
     * Пиксельные координаты y для списка точек.
     *
     * @param points точки в логических координатах
     * @return массив координат по вертикали
     */
    public double[] screenYs(List<Point> points) {
        return points.stream().mapToDouble(p -> toScreenY(p.y())).toArray();
    }
}
