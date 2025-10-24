package assign2;

public class Standing {
	 private Team team;
	    private int played;
	    private int won;
	    private int drawn;
	    private int lost;
	    private int goalsFor;
	    private int goalsAgainst;
	    private int points;

	    public Standing(Team team) {
	        this.team = team;
	    }

	    public Team getTeam() { return team; }
	    public int getPlayed() { return played; }
	    public int getWon() { return won; }
	    public int getDrawn() { return drawn; }
	    public int getLost() { return lost; }
	    public int getGoalsFor() { return goalsFor; }
	    public int getGoalsAgainst() { return goalsAgainst; }
	    public int getPoints() { return points; }

	    public int getGoalDifference() { return goalsFor - goalsAgainst; }

	    public void updateFromMatch(int scored, int conceded) {
	        played++;
	        goalsFor += scored;
	        goalsAgainst += conceded;
	        if (scored > conceded) { won++; points += 3; }
	        else if (scored == conceded) { drawn++; points += 1; }
	        else { lost++; }
	    }

	    @Override
	    public String toString() {
	        return String.format("%s: Pts=%d, P=%d, W=%d, D=%d, L=%d, GF=%d, GA=%d, GD=%d",
	                team.getName(), points, played, won, drawn, lost, goalsFor, goalsAgainst, getGoalDifference());
	    }

	    public int compareTo(Standing o) {
	        if (this.points != o.points) return Integer.compare(o.points, this.points);
	        if (this.getGoalDifference() != o.getGoalDifference()) return Integer.compare(o.getGoalDifference(), this.getGoalDifference());
	        if (this.goalsFor != o.goalsFor) return Integer.compare(o.goalsFor, this.goalsFor);
	        return this.team.getName().compareToIgnoreCase(o.team.getName());
	    }
}
