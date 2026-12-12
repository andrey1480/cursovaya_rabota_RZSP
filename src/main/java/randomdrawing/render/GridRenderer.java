package randomdrawing.render;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import randomdrawing.model.CoordinateArea;
import randomdrawing.model.GridSettings;

/** Рисует координатную сетку, оси и подписи делений. */
public class GridRenderer {

    private static final Color GRID_COLOR = Color.web("#d9d9d9");
    private static final Color AXIS_COLOR = Color.web("#555555");
    private static final double MIN_LABEL_GAP_PX = 36;
    private static final double EPS = 1e-9;

    private final CoordinateArea area;
    private final GridSettings grid;
    private final CoordinateTransform transform;

    /**
     * Создает отрисовщик сетки.
     *
     * @param area      область координат
     * @param grid      настройки сетки
     * @param transform перевод координат в пиксели
     */
    public GridRenderer(CoordinateArea area, GridSettings grid, CoordinateTransform transform) {
        this.area = area;
        this.grid = grid;
        this.transform = transform;
    }

    /**
     * Рисует сетку и подписи, если сетка включена.
     *
     * @param gc графический контекст холста
     */
    public void draw(GraphicsContext gc) {
        if (!grid.enabled()) {
            return;
        }
        gc.setFont(Font.font(11));
        gc.setTextAlign(TextAlignment.CENTER);
        int labelEvery = Math.max(1, (int) Math.ceil(MIN_LABEL_GAP_PX / (grid.step() * transform.scale())));
        drawVerticalLines(gc, labelEvery);
        drawHorizontalLines(gc, labelEvery);
    }

    private void drawVerticalLines(GraphicsContext gc, int labelEvery) {
        long first = firstIndex(area.xMin());
        long last = lastIndex(area.xMax());
        for (long i = first; i <= last; i++) {
            double value = i * grid.step();
            double px = transform.toScreenX(value);
            setLineStyle(gc, value);
            gc.strokeLine(px, transform.plotTop(), px, transform.plotTop() + transform.plotHeight());
            if (i % labelEvery == 0) {
                gc.setFill(AXIS_COLOR);
                gc.fillText(format(value), px, transform.plotTop() + transform.plotHeight() + 15);
            }
        }
    }

    private void drawHorizontalLines(GraphicsContext gc, int labelEvery) {
        long first = firstIndex(area.yMin());
        long last = lastIndex(area.yMax());
        gc.setTextAlign(TextAlignment.RIGHT);
        for (long i = first; i <= last; i++) {
            double value = i * grid.step();
            double py = transform.toScreenY(value);
            setLineStyle(gc, value);
            gc.strokeLine(transform.plotLeft(), py, transform.plotLeft() + transform.plotWidth(), py);
            if (i % labelEvery == 0) {
                gc.setFill(AXIS_COLOR);
                gc.fillText(format(value), transform.plotLeft() - 6, py + 4);
            }
        }
    }

    private long firstIndex(double min) {
        return (long) Math.ceil(min / grid.step() - EPS);
    }

    private long lastIndex(double max) {
        return (long) Math.floor(max / grid.step() + EPS);
    }

    private void setLineStyle(GraphicsContext gc, double value) {
        boolean isAxis = Math.abs(value) < EPS;
        gc.setStroke(isAxis ? AXIS_COLOR : GRID_COLOR);
        gc.setLineWidth(isAxis ? 1.5 : 1);
    }

    private String format(double value) {
        if (Math.abs(value - Math.rint(value)) < EPS) {
            return String.valueOf((long) Math.rint(value));
        }
        return String.format("%.2f", value);
    }
}
