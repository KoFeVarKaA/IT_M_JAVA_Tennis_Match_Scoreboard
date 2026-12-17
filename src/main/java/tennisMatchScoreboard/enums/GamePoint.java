package tennisMatchScoreboard.enums;

import lombok.Getter;

@Getter
public enum GamePoint {
    ZERO("0"),
    FIFTEEN("15"),
    THIRTY("30"),
    FORTY("40"),
    LESS("Меньше"),
    MORE("Больше"),
    EQUALS("Равно");

    private final String value;

    GamePoint(String value) {
        this.value = value;
    }
}
