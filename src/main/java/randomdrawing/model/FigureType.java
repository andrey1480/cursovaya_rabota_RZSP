package randomdrawing.model;

/** Типы базовых фигур, которые умеет генерировать программа. */
public enum FigureType {
    /** Отрезок прямой. */
    LINE("Линия"),
    /** Окружность. */
    CIRCLE("Окружность"),
    /** Прямоугольник со сторонами, параллельными осям. */
    RECTANGLE("Прямоугольник"),
    /** Произвольный треугольник. */
    TRIANGLE("Треугольник"),
    /** Дуга параболы. */
    PARABOLA("Парабола"),
    /** Равнобедренная трапеция. */
    TRAPEZOID("Трапеция");

    private final String label;

    FigureType(String label) {
        this.label = label;
    }

    /**
     * Возвращает название фигуры для интерфейса.
     *
     * @return название на русском языке
     */
    public String getLabel() {
        return label;
    }
}
