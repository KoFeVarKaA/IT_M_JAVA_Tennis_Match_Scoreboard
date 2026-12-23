package tennisMatchScoreboard.dao.memory;

import tennisMatchScoreboard.dao.OpenMatchDao;
import tennisMatchScoreboard.models.OpenMatch;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OpenMatchInMemoryDao implements OpenMatchDao {
    private final Map<UUID, OpenMatch> openMatches = new ConcurrentHashMap<>();

    @Override
    public Optional<OpenMatch> get(UUID uuid) {
        return Optional.ofNullable(openMatches.get(uuid));
    }

    @Override
    public void post(UUID uuid, OpenMatch obj) {
        openMatches.put(uuid, obj);
    }
}
