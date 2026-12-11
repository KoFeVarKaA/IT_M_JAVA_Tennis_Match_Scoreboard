package tennisMatchScoreboard.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "matches")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Player player1;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Player player2;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Player winner;

    public Match(Player player1, Player player2, Player winner) {
        this.player1 = Objects.requireNonNull(player1, "Player1 cant be null");
        this.player2 = Objects.requireNonNull(player2, "Player2 cant be null");
        this.winner = Objects.requireNonNull(winner, "Winner cant be null");

        if (player1.equals(player2)) {
            throw new IllegalArgumentException("Players must be different");
        }

        if (!winner.equals(player1) && !winner.equals(player2)) {
            throw new IllegalArgumentException("Winner must mutch one of players");
        }
    }
}
