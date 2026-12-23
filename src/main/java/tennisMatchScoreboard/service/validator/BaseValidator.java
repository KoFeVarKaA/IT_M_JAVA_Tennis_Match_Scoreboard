package tennisMatchScoreboard.service.validator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.exceptions.ValidationException;

public class BaseValidator {
    protected final Logger LOGGER = LoggerFactory.getLogger(getClass());

    protected final void throwInputError(String messageRequest, String message) {
        LOGGER.warn("{}: Ошибка валидации. {}", messageRequest, message);
        throw new ValidationException(message);
    }
}
