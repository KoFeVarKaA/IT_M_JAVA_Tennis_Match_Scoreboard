package tennisMatchScoreboard.service.validator;

public class PageValidator extends BaseValidator{
    public void validate(String messageRequest, String page) {
        try {
            Integer.parseInt(page);
        } catch (NumberFormatException e) {
            throwInputError(messageRequest, "Некорректный формат страницы");
        }
    }
}
