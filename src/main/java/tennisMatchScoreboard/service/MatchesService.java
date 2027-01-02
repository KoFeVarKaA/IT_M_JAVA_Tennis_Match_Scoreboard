package tennisMatchScoreboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.MatchDao;
import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.dto.request.MatchesGetRequestDto;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesGetResponseDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;
import tennisMatchScoreboard.entity.Match;
import tennisMatchScoreboard.mappers.MatchResponseMapper;
import tennisMatchScoreboard.mappers.MatchesResponseMapper;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.List;
import java.util.UUID;

public class MatchesService {
    private final OpenMatchDao openMatchDao;
    private final MatchDao matchDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchesService.class);

    private final int LIMIT = 4; // Количество записей на одной странице

    public MatchesService (OpenMatchDao openMatchDao, MatchDao matchDao) {
        this.openMatchDao = openMatchDao;
        this.matchDao = matchDao;
    }

    // Дописать mapper (перевести на MapStruct) и dao
    public MatchesGetResponseDto getMatches(MatchesGetRequestDto dto){
        boolean hasFilter = dto.playerName() == null || dto.playerName().isBlank();

        long countMatches = hasFilter
                ? matchDao.countByPlayerName(dto.playerName())
                : matchDao.countAll();
        int totalPages = (int) Math.ceil((double) countMatches / LIMIT);
        int page = Integer.parseInt(dto.page());
        if (page < 0) { page = 0; }
        else if (page > totalPages) { page = totalPages; }

        List<Match> Matches = hasFilter
                ? matchDao.findByPlayerName(dto.playerName(), LIMIT, page*LIMIT)
                : matchDao.getAll(LIMIT, page*LIMIT);

        return MatchesResponseMapper.toResponseDto(Matches, page, totalPages);
    }

    public MatchesPostResponseDto postMatch (MatchesPostRequestDto dto) {
        UUID uuid = UUID.randomUUID();
        openMatchDao.post(uuid, new OpenMatch(
                uuid,
                dto.firstPlayerName(),
                dto.secondPlayerName()
        ));
        return new MatchesPostResponseDto(uuid);
    }
}
