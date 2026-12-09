package tennisMatchScoreboard.service.validator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.exceptions.ValidationException;

public class PlayerValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlayerValidator.class);

    public static void validate(String messageRequest, String playerName) {

    }

    private static void throwInputError(String messageRequest, String message) {
        LOGGER.warn("{}: Ошибка валидации Player. {}", messageRequest, message);
        throw new ValidationException(message);
    }
}
