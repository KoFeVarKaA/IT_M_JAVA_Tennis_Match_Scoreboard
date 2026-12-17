package tennisMatchScoreboard.models;

import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.enums.GamePoint;

@Getter
@Setter
public class PlayerState {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlayerState.class);

    private String name;

    private GamePoint point = GamePoint.ZERO;
    private int tieBreakPoint = 0;
    private int games = 0;
    private int sets = 0;

    public PlayerState (String name) {
        this.name = name;
    }

    public void addPoint() {
        switch (this.point) {
            case ZERO -> setPoint(GamePoint.FIFTEEN);
            case FIFTEEN -> setPoint(GamePoint.THIRTY);
            case THIRTY -> setPoint(GamePoint.FORTY);
            default -> {
                String message = "Невозможно добавить очко при значении" + this.point;
                LOGGER.error(message);
                throw new IllegalArgumentException(message);
            }
        }
    }

    public void addTieBreakPoint () {this.tieBreakPoint ++;}
    public void addGame() {this.games ++;}
    public void addSet() {this.sets ++;}

    public void resetPoint() {this.point = GamePoint.ZERO;}
    public void resetTieBreakPoint() {this.tieBreakPoint = 0;}
    public void resetGames() {this.games = 0;}
    public void resetSets() {this.sets = 0;}
}
