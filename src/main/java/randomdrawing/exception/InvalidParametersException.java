package randomdrawing.exception;

/**
 * Ошибка во входных параметрах генерации рисунка.
 * Сообщение предназначено для показа пользователю.
 */
public class InvalidParametersException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    /**
     * Создает исключение с понятным пользователю сообщением.
     *
     * @param message описание проблемы
     */
    public InvalidParametersException(String message) {
        super(message);
    }
}
