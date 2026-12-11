package tennisMatchScoreboard.dao;

import tennisMatchScoreboard.entity.Match;

import java.util.UUID;

public interface OpenMatchDao {
    UUID post(Match entity);
}
