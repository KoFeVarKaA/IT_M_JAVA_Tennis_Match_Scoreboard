package tennisMatchScoreboard.dto.response;

public record ScoreResponseDto (
    PlayerResponseDto firstPlayer,
    PlayerResponseDto secondPlayer,
    String winnerName
) {}
