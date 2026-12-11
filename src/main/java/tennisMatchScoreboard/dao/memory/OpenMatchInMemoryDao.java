package tennisMatchScoreboard.dao.memory;

import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.entity.Match;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OpenMatchInMemoryDao implements OpenMatchDao {
    private final Map<UUID, Match> OpenMatches= new ConcurrentHashMap<>();

    @Override
    public UUID post(Match entity) {
        UUID uuid = UUID.randomUUID();
        OpenMatches.put(uuid, entity);
        return uuid;
    }
}
