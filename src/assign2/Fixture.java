package assign2;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Fixture {
	private String id;
    private Team home;
    private Team away;
    private LocalDateTime dateTime;

    public Fixture(String id, Team home, Team away, LocalDateTime dateTime) {
        this.id = id;
        this.home = home;
        this.away = away;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public Team getHome() { return home; }
    public Team getAway() { return away; }
    public LocalDateTime getDateTime() { return dateTime; }

    public boolean involvesTeam(String teamId) {
        return home.getId().equals(teamId) || away.getId().equals(teamId);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Fixture %s: %s vs %s at %s", id, home.getName(), away.getName(), dateTime.format(fmt));
    }
}
