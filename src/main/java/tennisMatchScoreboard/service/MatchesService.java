package tennisMatchScoreboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;

public class MatchesService {
    private final OpenMatchDao dao;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchesService.class);

    public MatchesService (OpenMatchDao dao) {this.dao = dao;}

    public MatchesPostResponseDto postMatch (MatchesPostRequestDto dto) {

    }
}
