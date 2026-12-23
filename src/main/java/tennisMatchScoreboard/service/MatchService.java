package tennisMatchScoreboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.dto.request.MatchPostRequestDto;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;
import tennisMatchScoreboard.enums.PlayerNumber;
import tennisMatchScoreboard.exceptions.ObjectNotFoundException;
import tennisMatchScoreboard.exceptions.ValidationException;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.NoSuchElementException;
import java.util.UUID;

public class MatchService {
    private final OpenMatchDao dao;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchService.class);

    public MatchService (OpenMatchDao dao) {this.dao = dao;}

    public void addPoint (MatchPostRequestDto dto) {
        OpenMatch match;

        try {
            match = dao.get(dto.uuid()).orElseThrow();
        } catch (NoSuchElementException e) {
            String message = "матч с uuid = %s не найден".formatted(dto.uuid());
            LOGGER.warn("Ошибка получения матча. {}", message);
            throw new ObjectNotFoundException(message);
        }

        if (dto.name().equals(match.getFirstPlayerState().getName())) {
            match.addPoint(PlayerNumber.ONE);
        } else if (dto.name().equals(match.getSecondPlayerState().getName())){
            match.addPoint(PlayerNumber.TWO);
        } else {
            throw new ValidationException(
                "Имя игрока %s не совпало ни с одним из имен участников матча %s или %s"
                        .formatted(dto.name(),
                                match.getFirstPlayerState().getName(),
                                match.getSecondPlayerState().getName()));
        }
    }
}
