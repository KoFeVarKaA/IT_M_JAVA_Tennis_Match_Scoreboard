package tennisMatchScoreboard.service.validator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.exceptions.ValidationException;

import java.math.BigDecimal;
import java.util.UUID;

public class UuidValidator extends BaseValidator{
    public void validate(String messageRequest, String uuid) {
        try {
            UUID.fromString(uuid);
        } catch (IllegalArgumentException e) {
            throwInputError(messageRequest,
                    "Неверный формат uuid");
        }
    }
}
