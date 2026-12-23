package tennisMatchScoreboard.dto.request;

import java.util.UUID;

public record MatchPostRequestDto(
        UUID uuid,
        String name
) {}
