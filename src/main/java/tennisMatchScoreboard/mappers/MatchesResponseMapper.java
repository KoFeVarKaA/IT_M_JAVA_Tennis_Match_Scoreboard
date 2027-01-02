package tennisMatchScoreboard.mappers;

import tennisMatchScoreboard.dto.response.CompletedMatchResponseDto;
import tennisMatchScoreboard.dto.response.MatchesGetResponseDto;
import tennisMatchScoreboard.entity.Match;

import java.util.List;

public class MatchesResponseMapper {
    public static CompletedMatchResponseDto toDto(Match match) {
        return new CompletedMatchResponseDto(
                match.getPlayer1().getName(),
                match.getPlayer2().getName(),
                match.getWinner().getName()
        );
    }

    public static List<CompletedMatchResponseDto> toDtoList(List<Match> matches) {
        return matches.stream()
                .map(MatchesResponseMapper::toDto)
                .toList();
    }

    public static MatchesGetResponseDto toResponseDto(
            List<Match> matches, int page, int totalPages) {
        return new MatchesGetResponseDto(
                toDtoList(matches),
                page,
                totalPages
        );
    }
}
