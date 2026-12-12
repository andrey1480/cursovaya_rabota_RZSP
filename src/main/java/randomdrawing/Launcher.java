package randomdrawing;

import javafx.application.Application;
import randomdrawing.gui.MainApp;

/**
 * Точка входа. Отдельный класс без наследования от Application нужен,
 * чтобы приложение можно было запускать как обычный jar-файл.
 */
public final class Launcher {

    private Launcher() {
    }

    /**
     * Запускает графический интерфейс.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Application.launch(MainApp.class, args);
    }
}
