package randomdrawing.model;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

import randomdrawing.exception.InvalidParametersException;

/**
 * Полный набор входных параметров генерации рисунка.
 *
 * @param counts  количество фигур каждого типа
 * @param area    область координат
 * @param density кучность фигур от 0 (равномерно) до 1 (сильные скопления)
 * @param grid    настройки координатной сетки
 * @param seed    зерно генератора случайных чисел или null для случайного рисунка
 */
public record DrawingParameters(Map<FigureType, Integer> counts, CoordinateArea area,
                                double density, GridSettings grid, Long seed) {

    /** Максимальное общее число фигур, чтобы приложение не зависало. */
    public static final int MAX_FIGURES = 5000;

    /** Максимальное число линий сетки по одной оси. */
    public static final int MAX_GRID_LINES = 400;

    /** Проверяет все параметры и делает неизменяемую копию словаря количеств. */
    public DrawingParameters {
        counts = copyCounts(counts);
        checkTotal(counts);
        if (!(density >= 0 && density <= 1)) {
            throw new InvalidParametersException("Кучность должна быть в диапазоне от 0 до 1");
        }
        checkGridDensity(area, grid);
    }

    /**
     * Общее число фигур на рисунке.
     *
     * @return сумма количеств по всем типам
     */
    public int totalCount() {
        return counts.values().stream().mapToInt(Integer::intValue).sum();
    }

    private static Map<FigureType, Integer> copyCounts(Map<FigureType, Integer> source) {
        Map<FigureType, Integer> copy = new EnumMap<>(FigureType.class);
        source.forEach((type, count) -> {
            if (count < 0) {
                throw new InvalidParametersException(
                        "Количество фигур не может быть отрицательным: " + type.getLabel());
            }
            copy.put(type, count);
        });
        return Collections.unmodifiableMap(copy);
    }

    private static void checkTotal(Map<FigureType, Integer> counts) {
        long total = counts.values().stream().mapToLong(Integer::longValue).sum();
        if (total > MAX_FIGURES) {
            throw new InvalidParametersException(
                    "Слишком много фигур: максимум " + MAX_FIGURES + " суммарно");
        }
    }

    private static void checkGridDensity(CoordinateArea area, GridSettings grid) {
        if (!grid.enabled()) {
            return;
        }
        double lines = Math.max(area.width(), area.height()) / grid.step();
        if (lines > MAX_GRID_LINES) {
            throw new InvalidParametersException(
                    "Шаг сетки слишком мал: получится больше " + MAX_GRID_LINES + " линий");
        }
    }
}
