package tennisMatchScoreboard.dto.response;

public record CompletedMatchResponseDto(
   String firstPlayerName,
   String secondPlayerName,
   String winnerName
) {}
