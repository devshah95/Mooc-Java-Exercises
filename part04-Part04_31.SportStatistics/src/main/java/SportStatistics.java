
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int teamCount = 0;
        int winCount = 0;
        int lossCount = 0;
        ArrayList<Game> games = new ArrayList<>();

        System.out.println("File:");
        String file = scan.nextLine();
        System.out.println("Team:");
        String team = scan.nextLine();

        try (Scanner printer = new Scanner(Paths.get(file))) {
            while (printer.hasNextLine()) {
                String line = printer.nextLine();
                if (line.contains(team)) {
                    teamCount++;
                }
                String[] gameData = line.split(",");
                games.add(
                        new Game(gameData[0], gameData[1], Integer.valueOf(gameData[2]), Integer.valueOf(gameData[3])));
            }
        } catch (Exception e) {
            System.out.println("Error is " + e.getMessage());
        }

        for (Game g : games) {
            g.getWinner();
            g.getLoser();
            if (g.getWinner().equals(team)) {
                winCount++;
            }
            if (g.getLoser().equals(team)) {
                lossCount++;
            }
        }
        System.out.println("Games: " + teamCount);
        System.out.println("Wins: " + winCount);
        System.out.println("Losses: " + lossCount);
    }

}
