package assign2;
import java.time.LocalDateTime;

public class Match {
	private String id;
    private Fixture fixture;
    private LocalDateTime playedAt;
    private Result result;
    private boolean played;

    public Match(String id, Fixture fixture) {
        this.id = id;
        this.fixture = fixture;
        this.played = false;
    }

    public String getId() { return id; }
    public Fixture getFixture() { return fixture; }
    public boolean isPlayed() { return played; }
    public Result getResult() { return result; }

    public void recordResult(Result r, LocalDateTime playedAt) {
        this.result = r;
        this.playedAt = playedAt;
        this.played = true;
    }

    @Override
    public String toString() {
        return String.format("Match %s: %s | Played: %s | Result: %s",
                id,
                fixture.toString(),
                played ? playedAt.toString() : "No",
                played ? result.toString() : "N/A");
    }
}
