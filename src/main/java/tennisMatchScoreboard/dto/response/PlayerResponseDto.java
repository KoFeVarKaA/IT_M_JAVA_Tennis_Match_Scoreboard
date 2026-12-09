package tennisMatchScoreboard.dto.response;

public record PlayerResponseDto (
        String name,
        String points,
        int games,
        int sets,
        Integer tieBreakPoints
) {}
