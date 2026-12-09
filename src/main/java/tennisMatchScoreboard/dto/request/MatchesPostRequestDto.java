package tennisMatchScoreboard.dto.request;

public record MatchesPostRequestDto (
        String firstPlayerName,
        String secondPlayerName
) {}
