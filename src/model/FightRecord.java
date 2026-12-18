package model;

// class that represents a fight between 2 opponents
public class FightRecord{
    private static int nextId = 1; // fight id for autoincrementing, shared across all instances
    private final int fightId;
    private final Fighter winner;
    private final Fighter loser;
    private final String winBy;

    public FightRecord(Fighter winner, Fighter loser, String winBy){
        if (winner == null || loser == null || winner == loser){
            throw new IllegalArgumentException("A fight needs two different fighters.");
        }
        if (winBy == null || winBy.trim().isEmpty()){
            throw new IllegalArgumentException("Add how the fight was won.");
        }
        this.fightId = nextId++;
        this.winner = winner;
        this.loser = loser;
        this.winBy = winBy.trim();
    }

    public int getFightId(){
        return fightId;
    }

    public Fighter getWinner(){
        return winner;
    }

    public Fighter getLoser(){
        return loser;
    }

    public String getWinBy(){
        return winBy;
    }

    @Override // replace default toString() method
    public String toString(){
        return "Fight " + this.fightId + " ended with a " + this.winBy
                + " in favour of " + this.winner;
    }
}
