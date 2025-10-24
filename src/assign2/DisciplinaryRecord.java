package assign2;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DisciplinaryRecord {
	private List<DisciplinaryEntry> entries = new ArrayList<>();

    public void addEntry(DisciplinaryEntry e) {
        if (e != null) entries.add(e);
    }

    public List<DisciplinaryEntry> getAll() { return entries; }

    public List<DisciplinaryEntry> getForTeam(String teamId) {
        return entries.stream().filter(e -> e.getTeamId().equals(teamId)).collect(Collectors.toList());
    }

    public List<DisciplinaryEntry> getForPlayer(String playerId) {
        return entries.stream().filter(e -> playerId.equals(e.getPlayerId())).collect(Collectors.toList());
    }
}
