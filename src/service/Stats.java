package service;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;

public class Stats{
    public static int getFighterWins(ArrayList<FightRecord> fights, Fighter fighter){
        int wins = 0;
        for (FightRecord fight : fights){
            if (fight.getWinner().getUserId() == fighter.getUserId()){
                wins++;
            }
        }
        return wins;
    }

    public static int getFighterLosses(ArrayList<FightRecord> fights, Fighter fighter){
        int losses = 0;
        for (FightRecord fight : fights){
            if (fight.getLoser().getUserId() == fighter.getUserId()){
                losses++;
            }
        }
        return losses;
    }
}
