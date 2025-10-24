package assign2;

public class Player extends Person {
	private int jerseyNumber;
    private String position;
    private String teamId; 

    public Player(String id, String name, int jerseyNumber, String position, String teamId) {
        super(id, name);
        this.jerseyNumber = jerseyNumber;
        this.position = position;
        this.teamId = teamId;
    }

    public int getJerseyNumber() { return jerseyNumber; }
    public void setJerseyNumber(int jerseyNumber) { this.jerseyNumber = jerseyNumber; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    @Override
    public String toString() {
        return String.format("%s (No:%d, Pos:%s, TeamId:%s)", getName(), jerseyNumber, position, teamId);
    }
}
