package assign2;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DisciplinaryEntry {
	private String id;
    private String teamId;
    private String playerId; 
    private String type;
    private String notes;
    private LocalDateTime dateTime;

    public DisciplinaryEntry(String id, String teamId, String playerId, String type, String notes, LocalDateTime dateTime) {
        this.id = id;
        this.teamId = teamId;
        this.playerId = playerId;
        this.type = type;
        this.notes = notes;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public String getTeamId() { return teamId; }
    public String getPlayerId() { return playerId; }
    public String getType() { return type; }
    public String getNotes() { return notes; }
    public LocalDateTime getDateTime() { return dateTime; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("[%s] Team:%s Player:%s Type:%s Notes:%s Time:%s",
                id, teamId, playerId == null ? "-" : playerId, type, notes, dateTime.format(fmt));
    }
}
