package randomdrawing.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import randomdrawing.exception.InvalidParametersException;

/** Проверяет настройки сетки: шаг важен только для включенной сетки. */
class GridSettingsTest {

    @Test
    void positiveStepIsAccepted() {
        assertDoesNotThrow(() -> new GridSettings(true, 20));
    }

    @Test
    void stepIsIgnoredWhenGridIsDisabled() {
        assertDoesNotThrow(() -> new GridSettings(false, 0));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -5, Double.NaN, Double.POSITIVE_INFINITY})
    void wrongStepIsRejectedWhenGridIsEnabled(double step) {
        assertThrows(InvalidParametersException.class, () -> new GridSettings(true, step));
    }
}
