package assign2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public class Team {
	private String id;
    private String name;
    private List<Player> players;

    public Team(String id, String name) {
        this.id = id;
        this.name = name;
        this.players = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Player> getPlayers() { return players; }

    public boolean addPlayer(Player p) {
        if (p == null) return false;
        if (!Objects.equals(p.getTeamId(), this.id)) return false; 
        players.add(p);
        return true;
    }

    public boolean removePlayer(String playerId) {
        return players.removeIf(p -> p.getId().equals(playerId));
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (Players: %d)", name, id, players.size());
    }
}
