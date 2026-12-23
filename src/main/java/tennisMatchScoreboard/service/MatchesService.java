package tennisMatchScoreboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;
import tennisMatchScoreboard.entity.Match;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.UUID;

public class MatchesService {
    private final OpenMatchDao dao;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchesService.class);

    public MatchesService (OpenMatchDao dao) {this.dao = dao;}

    public MatchesPostResponseDto postMatch (MatchesPostRequestDto dto) {
        UUID uuid = UUID.randomUUID();
        dao.post(uuid, new OpenMatch(
                uuid,
                dto.firstPlayerName(),
                dto.secondPlayerName()
        ));
        return new MatchesPostResponseDto(uuid);
    }
}
