package tennisMatchScoreboard.service.validator;

import tennisMatchScoreboard.exceptions.ValidationException;

public class PathValidator extends BaseValidator{
    public void validate(String messageRequest, String pathInfo, int expectedLength) {
        if (pathInfo == null || pathInfo.equals("/")) {
            throw new ValidationException("В адресе запроса отсутствуют необходимые данные");
        }

        String[] parts = pathInfo.split("/");
        if (parts.length != expectedLength) {
            throw new ValidationException("Неверный формат пути запроса");
        }
    }
}
