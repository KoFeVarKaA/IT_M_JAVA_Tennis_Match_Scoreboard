package tennisMatchScoreboard.dao;

import tennisMatchScoreboard.entity.Match;

import java.util.List;

public interface MatchDao {
    long countAll();
    long countByPlayerName(String playerName);
    List<Match> getAll(int limit, int offset);
    List<Match> findByPlayerName(String playerName, int limit, int offset);
}
