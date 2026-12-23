package tennisMatchScoreboard.models;

import lombok.Getter;
import tennisMatchScoreboard.enums.GamePoint;
import tennisMatchScoreboard.enums.PlayerNumber;

import java.util.UUID;

@Getter
public class OpenMatch {
    private final UUID uuid;
    private final PlayerState firstPlayerState;
    private final PlayerState secondPlayerState;

    private boolean isTieBreak = false;
    private String winnerName = null;

    public OpenMatch (UUID uuid, String firstPlayerName, String secondPlayerName) {
        this.uuid = uuid;
        this.firstPlayerState = new PlayerState(firstPlayerName);
        this.secondPlayerState = new PlayerState(secondPlayerName);
    }

    public void addPoint(PlayerNumber playerNumber) {
        PlayerState winner;
        PlayerState loser;

        if(playerNumber == PlayerNumber.ONE) {
            winner = this.firstPlayerState;
            loser = this.secondPlayerState;
        }
        else {
            winner = this.secondPlayerState;
            loser = this.firstPlayerState;
        }

        if (isTieBreak) {
            addTieBreakPoint(winner, loser);
        } else {
            addRegularPoint(winner, loser);
        }

        checkGames(winner, loser);
        if (winner.getSets() == 2) {
            this.winnerName = winner.getName();
        }
    }

    private void addTieBreakPoint(PlayerState winner, PlayerState loser) {
        winner.addTieBreakPoint();

        if (winner.getTieBreakPoint() >= 7 &&
            winner.getTieBreakPoint() - loser.getTieBreakPoint() >= 2) {
            winner.addSet();
            resetGamesAndPoints(winner, loser);
        }
    }

    private void addRegularPoint(PlayerState winner, PlayerState loser) {
        if (    winner.getPoint().equals(GamePoint.ZERO) ||
                winner.getPoint().equals(GamePoint.FIFTEEN) ||
                winner.getPoint().equals(GamePoint.THIRTY)) {
            winner.addPoint();

            if (winner.getPoint().equals(GamePoint.FORTY) && loser.getPoint().equals(GamePoint.FORTY)) {
                winner.setPoint(GamePoint.EQUALS);
                winner.setPoint(GamePoint.EQUALS);
            }
        } else if (winner.getPoint().equals(GamePoint.FORTY) || winner.getPoint().equals(GamePoint.MORE)){
            winner.addGame();
            resetPoints(winner, loser);
        } else if (winner.getPoint().equals(GamePoint.EQUALS)) {
            winner.setPoint(GamePoint.MORE);
            loser.setPoint(GamePoint.LESS);
        } else if (winner.getPoint().equals(GamePoint.LESS)) {
            winner.setPoint(GamePoint.EQUALS);
            winner.setPoint(GamePoint.EQUALS);
        }
    }

    private void checkGames(PlayerState winner, PlayerState loser) {
        if (winner.getGames() == 6 && loser.getGames() == 6 &&
            !this.isTieBreak) {
            this.isTieBreak = true;
        } else if(winner.getGames() >= 6) {
            if (winner.getGames() - loser.getGames() >= 2){
                winner.addSet();
                resetGamesAndPoints(winner, loser);
            }
        }
    }

    private void resetPoints(PlayerState winner, PlayerState loser) {
        winner.resetPoint();
        loser.resetPoint();
    }

    private void resetGamesAndPoints(PlayerState winner, PlayerState loser) {
        resetPoints(winner, loser);
        winner.resetGames();
        loser.resetGames();
    }
}
