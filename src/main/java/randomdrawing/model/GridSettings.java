package randomdrawing.model;

import randomdrawing.exception.InvalidParametersException;

/**
 * Настройки координатной сетки.
 *
 * @param enabled показывать ли сетку
 * @param step    шаг сетки в единицах координат
 */
public record GridSettings(boolean enabled, double step) {

    /** Проверяет шаг сетки, если сетка включена. */
    public GridSettings {
        if (enabled && (!Double.isFinite(step) || step <= 0)) {
            throw new InvalidParametersException("Шаг сетки должен быть положительным числом");
        }
    }
}
