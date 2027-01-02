package tennisMatchScoreboard.dto.request;

public record MatchesGetRequestDto(
        String page,
        String playerName
) {
}
