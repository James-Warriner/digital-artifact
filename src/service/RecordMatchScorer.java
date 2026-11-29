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

        return weightDiff + recordDiff;
    }

    private int getRecordValue(Fighter fighter, ArrayList<FightRecord> records){
        int wins = Stats.getFighterWins(records, fighter);
        int losses = Stats.getFighterLosses(records, fighter);
        return wins - losses;
    }
}
