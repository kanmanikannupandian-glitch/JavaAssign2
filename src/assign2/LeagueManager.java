package assign2;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class LeagueManager {
	private Map<String, Team> teams = new HashMap<>();
    private Map<String, Player> players = new HashMap<>();
    private Map<String, Fixture> fixtures = new HashMap<>();
    private Map<String, Match> matches = new HashMap<>();
    private Map<String, Standing> standings = new HashMap<>();
    private DisciplinaryRecord disciplinaryRecord = new DisciplinaryRecord();
    private Scanner scanner = new Scanner(System.in);

    private int teamCounter = 1;
    private int playerCounter = 1;
    private int fixtureCounter = 1;
    private int matchCounter = 1;
    private int discCounter = 1;

    public static void main(String[] args) {
        LeagueManager app = new LeagueManager();
        app.run();
    }


    private void run() {
        while (true) {
            System.out.println("\n=== Sports League Menu ===");
            System.out.println("1. Add Team");
            System.out.println("2. Add Player");
            System.out.println("3. Create Fixture");
            System.out.println("4. Record Match Result");
            System.out.println("5. View Fixtures");
            System.out.println("6. View Standings");
            System.out.println("7. View Disciplinary Log");
            System.out.println("8. Add Disciplinary Entry");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addTeam(); break;
                    case "2": addPlayer(); break;
                    case "3": createFixture(); break;
                    case "4": recordMatchResult(); break;
                    case "5": viewFixtures(); break;
                    case "6": viewStandings(); break;
                    case "7": viewDisciplinaryLog(); break;
                    case "8": addDisciplinaryEntry(); break;
                    case "9": System.out.println("Bye!"); return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addTeam() {
        System.out.print("Team name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name required."); return; }
        String id = "T" + (teamCounter++);
        addTeamInternal(id, name);
        System.out.println("Added team " + name + " with id " + id);
    }

    private void addTeamInternal(String id, String name) {
        Team t = new Team(id, name);
        teams.put(id, t);
        standings.put(id, new Standing(t));
    }

    private void addPlayer() {
        if (teams.isEmpty()) { System.out.println("Create teams first."); return; }
        System.out.print("Player name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Jersey number: ");
        int jersey = parseIntInput(scanner.nextLine().trim(), -1);
        if (jersey < 0) { System.out.println("Invalid jersey."); return; }
        System.out.print("Position: ");
        String pos = scanner.nextLine().trim();
        System.out.print("Team id: ");
        String teamId = scanner.nextLine().trim();
        if (!teams.containsKey(teamId)) { System.out.println("Invalid team id."); return; }

        String id = "P" + (playerCounter++);
        addPlayerInternal(id, name, jersey, pos, teamId);
        System.out.println("Added player " + name + " id " + id);
    }

    private void addPlayerInternal(String id, String name, int jersey, String pos, String teamId) {
        Player p = new Player(id, name, jersey, pos, teamId);
        players.put(id, p);
        Team t = teams.get(teamId);
        if (t != null) t.addPlayer(p);
    }

    private void createFixture() {
        if (teams.size() < 2) { System.out.println("Need at least 2 teams."); return; }
        System.out.println("Available teams:");
        teams.values().forEach(t -> System.out.println(t.getId() + " - " + t.getName()));
        System.out.print("Home team id: ");
        String homeId = scanner.nextLine().trim();
        System.out.print("Away team id: ");
        String awayId = scanner.nextLine().trim();
        if (homeId.equals(awayId)) { System.out.println("Teams must differ."); return; }
        Team home = teams.get(homeId), away = teams.get(awayId);
        if (home == null || away == null) { System.out.println("Invalid team ids."); return; }

        System.out.print("Date and time (yyyy-MM-dd HH:mm): ");
        String dt = scanner.nextLine().trim();
        LocalDateTime dateTime;
        try {
            dateTime = LocalDateTime.parse(dt, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }

        boolean clash = fixtures.values().stream().anyMatch(f ->
            f.getDateTime().equals(dateTime) && (f.involvesTeam(homeId) || f.involvesTeam(awayId))
        );
        if (clash) { System.out.println("Fixture clash detected for one of the teams at that time."); return; }

        String id = "F" + (fixtureCounter++);
        Fixture fixture = new Fixture(id, home, away, dateTime);
        fixtures.put(id, fixture);

        String mid = "M" + (matchCounter++);
        matches.put(mid, new Match(mid, fixture));

        System.out.println("Fixture created: " + fixture);
    }

    private void viewFixtures() {
        if (fixtures.isEmpty()) { System.out.println("No fixtures."); return; }
        fixtures.values().stream()
                .sorted(Comparator.comparing(Fixture::getDateTime))
                .forEach(f -> System.out.println(f.getId() + ": " + f.toString()));
    }
    private void recordMatchResult() {
        if (matches.isEmpty()) { System.out.println("No matches."); return; }
        List<Map.Entry<String, Match>> unplayed = new ArrayList<>();
        for (Map.Entry<String, Match> e : matches.entrySet()) {
            if (!e.getValue().isPlayed()) unplayed.add(e);
        }
        if (unplayed.isEmpty()) { System.out.println("No unplayed matches."); return; }

        System.out.println("Unplayed matches:");
        unplayed.forEach(e -> {
            Fixture f = e.getValue().getFixture();
            System.out.println(e.getKey() + ": " + f.getHome().getName() + " vs " + f.getAway().getName() + " at " + f.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        });

        System.out.print("Choose match id: ");
        String mid = scanner.nextLine().trim();
        Match match = matches.get(mid);
        if (match == null) { System.out.println("Invalid match."); return; }
        if (match.isPlayed()) { System.out.println("Already played."); return; }

        System.out.print("Home goals: ");
        int hg = parseIntInput(scanner.nextLine().trim(), -1);
        System.out.print("Away goals: ");
        int ag = parseIntInput(scanner.nextLine().trim(), -1);
        if (hg < 0 || ag < 0) { System.out.println("Invalid goals."); return; }

        Result r = new Result(hg, ag);
        match.recordResult(r, LocalDateTime.now());
        System.out.println("Result recorded: " + match.getFixture().getHome().getName() + " " + r);
        updateStandings(match.getFixture().getHome(), match.getFixture().getAway(), r);
    }

    private void updateStandings(Team home, Team away, Result r) {
        Standing hs = standings.get(home.getId());
        Standing as = standings.get(away.getId());
        if (hs == null || as == null) {
            System.out.println("Missing standings entries.");
            return;
        }
        hs.updateFromMatch(r.getHomeGoals(), r.getAwayGoals());
        as.updateFromMatch(r.getAwayGoals(), r.getHomeGoals());
        System.out.println("Standings updated.");
    }

    private void viewStandings() {
        if (standings.isEmpty()) { System.out.println("No standings."); return; }
        List<Standing> list = new ArrayList<>(standings.values());
        Collections.sort(list,(s1,s2)->Integer.compare(s2.getPoints(),s1.getPoints()));
        System.out.println("=== Standings ===");
        int pos = 1;
        for (Standing s : list) {
            System.out.printf("%2d. %s\n", pos++, s.toString());
        }
    }
    private void addDisciplinaryEntry() {
        System.out.println("Add Disciplinary Entry");
        System.out.print("Team id: ");
        String teamId = scanner.nextLine().trim();
        if (!teams.containsKey(teamId)) { System.out.println("Invalid team id."); 
        return; 
        }
        System.out.print("Player id (or leave blank): ");
        String playerId = scanner.nextLine().trim();
        if (!playerId.isEmpty() && !players.containsKey(playerId)) { System.out.println("Invalid player id."); 
        return; }
        System.out.print("Type (Yellow Card / Red Card / Fine): ");
        String type = scanner.nextLine().trim();
        if (type.isEmpty()) { System.out.println("Type required."); 
        return; }
        System.out.print("Notes: ");
        String notes = scanner.nextLine().trim();

        String id = "D" + (discCounter++);
        DisciplinaryEntry entry = new DisciplinaryEntry(id, teamId, playerId.isEmpty() ? null : playerId, type, notes, LocalDateTime.now());
        disciplinaryRecord.addEntry(entry);
        System.out.println("Disciplinary record added: " + entry);
    }

    private void viewDisciplinaryLog() {
        List<DisciplinaryEntry> all = disciplinaryRecord.getAll();
        if (all.isEmpty()) { System.out.println("No disciplinary records."); 
        return; }
        all.forEach(e -> System.out.println(e.toString()));
    }

    private int parseIntInput(String s, int defaultVal) {
        try { return Integer.parseInt(s); } catch (Exception e) { 
        	return defaultVal; }
    }
}
