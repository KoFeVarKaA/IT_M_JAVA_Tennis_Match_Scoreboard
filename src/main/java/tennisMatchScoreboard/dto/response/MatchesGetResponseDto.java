package tennisMatchScoreboard.dto.response;

import java.util.List;

public record MatchesGetResponseDto (
   List<CompletedMatchResponseDto> matches,
   int currentPage,
   int totalPages
) {}
