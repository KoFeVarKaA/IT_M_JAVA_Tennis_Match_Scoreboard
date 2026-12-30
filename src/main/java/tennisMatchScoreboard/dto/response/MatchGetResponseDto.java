package tennisMatchScoreboard.dto.response;

public record MatchGetResponseDto(
        PlayerResponseDto firstPlayer,
        PlayerResponseDto secondPlayer,
        String winnerName
) {}
