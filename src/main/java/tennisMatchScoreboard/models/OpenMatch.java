package tennisMatchScoreboard.models;

import tennisMatchScoreboard.enums.GamePoint;
import tennisMatchScoreboard.enums.PlayerNumber;

import java.util.UUID;

public record OpenMatch(
        UUID uuid,
        PlayerState firstPlayerState,
        PlayerState secondPlayerState) {
    private static final int SETS_TO_WIN = 2;
    private static final int GAMES_FOR_TIEBREAK = 6;
    private static final int GAMES_TO_WIN_SET = 6;
    private static final int TIEBREAK_POINTS_TO_WIN = 7;

    public OpenMatch(UUID uuid, String firstPlayerName, String secondPlayerName) {
        this(uuid, new PlayerState(firstPlayerName), new PlayerState(secondPlayerName));
    }

    public String getWinnerName() {
        if (firstPlayerState.getSets() == SETS_TO_WIN) {
            return firstPlayerState.getName();
        }
        if (secondPlayerState.getSets() == SETS_TO_WIN) {
            return secondPlayerState.getName();
        }
        return null;
    }

    public void addPoint(PlayerNumber playerNumber) {
        if (getWinnerName() != null) {
            throw new IllegalStateException("Матч уже завершён");
        }

        PlayerState winner;
        PlayerState loser;

        if (playerNumber == PlayerNumber.ONE) {
            winner = this.firstPlayerState;
            loser = this.secondPlayerState;
        } else {
            winner = this.secondPlayerState;
            loser = this.firstPlayerState;
        }

        if (isTieBreak()) {
            addTieBreakPoint(winner, loser);
        } else {
            addRegularPoint(winner, loser);
            checkGames(winner, loser);
        }
    }

    private void addTieBreakPoint(PlayerState winner, PlayerState loser) {
        winner.addTieBreakPoint();

        if (winner.getTieBreakPoint() >= TIEBREAK_POINTS_TO_WIN &&
                winner.getTieBreakPoint() - loser.getTieBreakPoint() >= 2) {
            winner.addSet();
            resetGamesAndPoints(winner, loser);
        }
    }

    private void addRegularPoint(PlayerState winner, PlayerState loser) {
        if (winner.getPoint().equals(GamePoint.ZERO) ||
                winner.getPoint().equals(GamePoint.FIFTEEN) ||
                winner.getPoint().equals(GamePoint.THIRTY)) {
            winner.addPoint();

            if (winner.getPoint().equals(GamePoint.FORTY) &&
                    loser.getPoint().equals(GamePoint.FORTY)) {
                winner.setPoint(GamePoint.EQUALS);
                loser.setPoint(GamePoint.EQUALS);
            }
        } else if (winner.getPoint().equals(GamePoint.FORTY) ||
                winner.getPoint().equals(GamePoint.MORE)) {
            winner.addGame();
            resetPoints(winner, loser);
        } else if (winner.getPoint().equals(GamePoint.EQUALS)) {
            winner.setPoint(GamePoint.MORE);
            loser.setPoint(GamePoint.LESS);
        } else if (winner.getPoint().equals(GamePoint.LESS)) {
            winner.setPoint(GamePoint.EQUALS);
            loser.setPoint(GamePoint.EQUALS);
        }
    }

    private void checkGames(PlayerState winner, PlayerState loser) {
        if (winner.getGames() >= GAMES_TO_WIN_SET) {
            if (winner.getGames() - loser.getGames() >= 2) {
                winner.addSet();
                resetGamesAndPoints(winner, loser);
            }
        }
    }

    public boolean isTieBreak() {
        return firstPlayerState.getGames() == GAMES_FOR_TIEBREAK
                && secondPlayerState.getGames() == GAMES_FOR_TIEBREAK;
    }

    private void resetPoints(PlayerState winner, PlayerState loser) {
        winner.resetPoint();
        loser.resetPoint();
        winner.resetTieBreakPoint();
        loser.resetTieBreakPoint();
    }

    private void resetGamesAndPoints(PlayerState winner, PlayerState loser) {
        resetPoints(winner, loser);
        winner.resetGames();
        loser.resetGames();
    }
}
