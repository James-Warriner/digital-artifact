package service;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;

public class MatchMaker{
    private final MatchScorer scorer;

    public MatchMaker(MatchScorer scorer){
        this.scorer = scorer;
    }

    public Fighter findBestMatch(Fighter user, ArrayList<Fighter> fighters, ArrayList<FightRecord> records){
        Fighter bestMatch = null;
        double bestScore = Double.MAX_VALUE; // start with maximum double value. Best = lowest

        for (Fighter fighter : fighters){
            if (fighter.getUserId() == user.getUserId()){ //dont match the user to themselves
                continue;
            }
            double score = scorer.score(user, fighter, records); // lower score means a closer match
            if (score < bestScore){
                bestMatch = fighter;
                bestScore = score;
            }
        }

        // Returns null if no fighter is found
        return bestMatch;
    }
}
