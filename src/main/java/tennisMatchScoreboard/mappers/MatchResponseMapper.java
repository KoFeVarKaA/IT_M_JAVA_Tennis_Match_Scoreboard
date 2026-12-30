package tennisMatchScoreboard.mappers;

import tennisMatchScoreboard.dto.response.MatchGetResponseDto;
import tennisMatchScoreboard.dto.response.PlayerResponseDto;
import tennisMatchScoreboard.models.OpenMatch;
import tennisMatchScoreboard.models.PlayerState;

public class MatchResponseMapper {
    public static MatchGetResponseDto toResponseDto(OpenMatch match) {
        return new MatchGetResponseDto(
                PlayerResponseMapper.toPlayerDto(
                        match.firstPlayerState(), match.isTieBreak()),
                PlayerResponseMapper.toPlayerDto(
                        match.secondPlayerState(), match.isTieBreak()),
                match.getWinnerName()
        );
    }


}
