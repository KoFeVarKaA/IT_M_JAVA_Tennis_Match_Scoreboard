package tennisMatchScoreboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.dto.request.MatchGetRequestDto;
import tennisMatchScoreboard.dto.request.MatchPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchGetResponseDto;
import tennisMatchScoreboard.enums.PlayerNumber;
import tennisMatchScoreboard.exceptions.ObjectNotFoundException;
import tennisMatchScoreboard.exceptions.ValidationException;
import tennisMatchScoreboard.mappers.MatchResponseMapper;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.NoSuchElementException;
import java.util.UUID;

public class MatchService {
    private final OpenMatchDao dao;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchService.class);

    public MatchService (OpenMatchDao dao) {this.dao = dao;}

    public MatchGetResponseDto getMatch(MatchGetRequestDto dto) {
        OpenMatch match = getMatch(dto.uuid());
        return MatchResponseMapper.toResponseDto(match);
    }

    public MatchGetResponseDto addPoint (MatchPostRequestDto dto) {
        OpenMatch match = getMatch(dto.uuid());

        if (dto.name().equals(match.firstPlayerState().getName())) {
            match.addPoint(PlayerNumber.ONE);
        } else if (dto.name().equals(match.secondPlayerState().getName())){
            match.addPoint(PlayerNumber.TWO);
        } else {
            throw new ValidationException(
                "Имя игрока %s не совпало ни с одним из имен участников матча %s или %s"
                        .formatted(dto.name(),
                                match.firstPlayerState().getName(),
                                match.secondPlayerState().getName()));
        }
        return MatchResponseMapper.toResponseDto(match);
    }

    private OpenMatch getMatch(UUID uuid) {
        try {
            return dao.get(uuid).orElseThrow();
        } catch (NoSuchElementException e) {
            String message = "матч с uuid = %s не найден".formatted(uuid);
            LOGGER.warn("Ошибка получения матча. {}", message);
            throw new ObjectNotFoundException(message);
        }
    }
}
