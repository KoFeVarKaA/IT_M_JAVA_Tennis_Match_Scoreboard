package tennisMatchScoreboard.mappers;

import tennisMatchScoreboard.dto.response.PlayerResponseDto;
import tennisMatchScoreboard.models.PlayerState;

public class PlayerResponseMapper {
    public static PlayerResponseDto toPlayerDto(PlayerState state, boolean isTieBreak) {
        String points = isTieBreak ? null : state.getPoint().getValue();
        Integer tieBreakPoints = isTieBreak ? state.getTieBreakPoint() : null;

        return new PlayerResponseDto(
                state.getName(),
                points,
                state.getGames(),
                state.getSets(),
                tieBreakPoints
        );
    }
}
