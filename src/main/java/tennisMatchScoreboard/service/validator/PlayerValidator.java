package tennisMatchScoreboard.service.validator;

public class PlayerValidator extends BaseValidator{
    private final String PLAYER_NAME_REGEX = "^(?=.*\\p{L})[\\p{L}\\p{N}\\s'-]+$";

    public void validateNames(
            String messageRequest, String firstPlayerName, String secondPlayerName) {
        validate(messageRequest, firstPlayerName);
        validate(messageRequest, secondPlayerName);
        if (firstPlayerName.equals(secondPlayerName)) {
            throwInputError(messageRequest, "Имена игроков не могут совпадать");
        }
    }

    public void validate(String messageRequest, String playerName) {
        if (playerName == null) {
            throwInputError(messageRequest, "Переданное поле пустое");
        } else if (playerName.length() < 3) {
            throwInputError(messageRequest,
                    "Длина имени игрока должна составлять хотя бы 3 символа");
        } else if (playerName.length() >= 45) {
            throwInputError(messageRequest,
                    "Максимальная длина имени игрока - 45 символов");
        } else if (!playerName.matches(PLAYER_NAME_REGEX)) {
            throwInputError(messageRequest,
                    "Максимальная длина имени игрока - 45 символов");
        }
    }
}
