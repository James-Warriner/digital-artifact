package service;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;

public class RecordMatchScorer implements MatchScorer{
    @Override
    public double score(Fighter user, Fighter opponent, ArrayList<FightRecord> records){
        double weightDiff = Math.abs(user.getWeight() - opponent.getWeight());

        int userRecord = getRecordValue(user, records);

        int opponentRecord = getRecordValue(opponent, records);
        
        int recordDiff = Math.abs(userRecord - opponentRecord);

        // Weight difference counts less than fight history
        return (weightDiff * 0.8) + recordDiff;
    }

    private int getRecordValue(Fighter fighter, ArrayList<FightRecord> records){
        int wins = Stats.getFighterWins(records, fighter);
        int losses = Stats.getFighterLosses(records, fighter);
        // Fighters with no recorded fights start at zero.
        return wins - losses;
    }
}
