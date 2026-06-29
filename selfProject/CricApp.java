import java.util.Scanner;

// --- EXCEPTION HANDLING (g) ---
class InvalidBallException extends Exception {
    public InvalidBallException(String message) {
        super(message);
    }
}

// --- ABSTRACTION (e) ---
interface MatchInfo {
    void showScore();
}

// --- CLASS, OBJECT & ENCAPSULATION (a, c) ---
class Player {
    String name;
    int runs, balls, fours, sixes;
    int wkts, runsConceded;

    Player(String name) {
        this.name = name; // KEYWORD: this (f)
    }
}

class Team implements MatchInfo {
    String teamName;
    Player[] squad = new Player[11]; // Array of Objects (a)
    int totalScore = 0, wickets = 0;

    Team(String name, Scanner sc) {
        this.teamName = name;
        System.out.println("\n--- Registering Players for " + name + " ---");
        for (int i = 0; i < 11; i++) {
            System.out.print("Player " + (i + 1) + " name: ");
            squad[i] = new Player(sc.next());
        }
    }

    @Override
    public void showScore() {
        System.out.println(teamName + " Score: " + totalScore + "/" + wickets);
    }
}

public class CricApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== DU UNIVERSITY CRICKET SYSTEM ===");
        System.out.print("Enter Match Overs: ");
        int overs = sc.nextInt();

        Team t1 = new Team("Team A", sc);
        Team t2 = new Team("Team B", sc);

        // INNINGS 1
        System.out.println("\n--- INNINGS 1 STARTS ---");
        playInnings(t1, t2, overs, -1); // -1 means no target to chase yet

        // INNINGS 2
        System.out.println("\n--- INNINGS 2 STARTS (Target: " + (t1.totalScore + 1) + ") ---");
        playInnings(t2, t1, overs, t1.totalScore);

        // FINAL RESULT
        System.out.println("\n============================");
        if (t2.totalScore > t1.totalScore) {
            System.out.println("CONGRATULATIONS! " + t2.teamName + " WINS BY " + (10 - t2.wickets) + " WICKETS!");
        } else if (t1.totalScore > t2.totalScore) {
            System.out.println("CONGRATULATIONS! " + t1.teamName + " WINS BY " + (t1.totalScore - t2.totalScore) + " RUNS!");
        } else {
            System.out.println("MATCH TIED!");
        }
        System.out.println("============================");
    }

    static void playInnings(Team batting, Team bowling, int overs, int target) {
        int striker = 0, nonStriker = 1, nextBat = 2, bowler = 10;

        for (int o = 1; o <= overs; o++) {
            for (int b = 1; b <= 6; b++) {
                // RULE 1: Stop if 10 wickets fall
                if (batting.wickets >= 10) {
                    System.out.println("ALL OUT!");
                    return;
                }

                // RULE 2: Stop if target is chased (Second Innings Logic)
                if (target != -1 && batting.totalScore > target) {
                    System.out.println("\nTARGET ACHIEVED!");
                    return; // Stops program for this team immediately
                }

                System.out.print("Over " + o + "." + b + " (" + batting.squad[striker].name + " vs " + bowling.squad[bowler].name + "): ");
                String res = sc.next();

                try {
                    if (res.equalsIgnoreCase("w")) { // Wide
                        batting.totalScore++; bowling.squad[bowler].runsConceded++; b--;
                    } else if (res.equalsIgnoreCase("n")) { // No-ball
                        batting.totalScore++; bowling.squad[bowler].runsConceded++; b--;
                    } else if (res.equalsIgnoreCase("k")) { // Wicket
                        batting.wickets++; bowling.squad[bowler].wkts++;
                        batting.squad[striker].balls++;
                        if (nextBat < 11) striker = nextBat++;
                    } else {
                        int r = Integer.parseInt(res);
                        if (r < 0 || r > 6) throw new InvalidBallException("Invalid Run");
                        batting.totalScore += r;
                        batting.squad[striker].runs += r;
                        batting.squad[striker].balls++;
                        bowling.squad[bowler].runsConceded += r;
                        if (r == 4) batting.squad[striker].fours++;
                        if (r == 6) batting.squad[striker].sixes++;
                        if (r % 2 != 0) { int t = striker; striker = nonStriker; nonStriker = t; }
                    }
                } catch (Exception e) {
                    System.out.println("Error. Re-bowl."); b--;
                }
            }
            // End of over logic
            int t = striker; striker = nonStriker; nonStriker = t;
            bowler = (bowler == 10) ? 9 : 10; // Change bowler[cite: 1]
            batting.showScore();
        }
    }
}