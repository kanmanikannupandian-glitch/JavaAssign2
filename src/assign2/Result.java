package assign2;

public class Result {
	private int homeGoals;
    private int awayGoals;

    public Result(int homeGoals, int awayGoals) {
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
    }

    public int getHomeGoals() { return homeGoals; }
    public int getAwayGoals() { return awayGoals; }

    public boolean isDraw() { return homeGoals == awayGoals; }

    @Override
    public String toString() {
        return String.format("%d - %d", homeGoals, awayGoals);
    }
}
