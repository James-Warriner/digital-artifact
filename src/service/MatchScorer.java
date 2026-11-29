package service;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;

public interface MatchScorer{
    double score(Fighter user, Fighter opponent, ArrayList<FightRecord> records);
}
