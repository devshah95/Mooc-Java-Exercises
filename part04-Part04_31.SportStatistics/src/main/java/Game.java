public class Game {
    private String team1;
    private String team2;
    private int team1Points;
    private int team2Points;

    public Game(String team1, String team2, int team1Points, int team2Points) {
        this.team1 = team1;
        this.team2 = team2;
        this.team1Points = team1Points;
        this.team2Points = team2Points;
    }

    public String getWinner() {
        if (this.team1Points > this.team2Points) {
            return team1;
        } else {
            return team2;
        }
    }

    public String getLoser() {
        if (this.team1Points > this.team2Points) {
            return team2;
        } else {
            return team1;
        }
    }
}
