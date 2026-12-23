package tennisMatchScoreboard.dao;

import tennisMatchScoreboard.entity.Match;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.Optional;
import java.util.UUID;

public interface OpenMatchDao {
    Optional<OpenMatch> get(UUID uuid);
    void post(UUID uuid, OpenMatch entity);
}
