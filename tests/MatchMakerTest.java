import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import service.MatchMaker;
import service.RecordMatchScorer;

public class MatchMakerTest{
    private Fighter james = new Fighter("James", "Warriner", 20, "Orthodox", "Kickboxing", 75);
    private Fighter emma = new Fighter("Emma", "Tagi", 19, "Orthodox", "Kickboxing", 59);
    private Fighter bruno = new Fighter("Bruno", "Warriner", 27, "Orthodox", "Boxing", 75);
    private RecordMatchScorer scorer = new RecordMatchScorer();
    private MatchMaker matchMaker = new MatchMaker(scorer);

    // ensure bruno is the closest match for james
    @Test
    public void findClosestMatch(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);
        fighters.add(emma);
        fighters.add(bruno);

        assertSame(bruno, matchMaker.findBestMatch(james, fighters, new ArrayList<>()));
    }

    
    @Test
    public void cannotMatchYourself(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);

        assertNull(matchMaker.findBestMatch(james, fighters, new ArrayList<>()));
    }

    @Test
    public void noFightersMeansNoMatch(){
        assertNull(matchMaker.findBestMatch(james, new ArrayList<>(), new ArrayList<>()));
    }

    @Test
    public void tiedScoresKeepFirstFighter(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);
        fighters.add(bruno);

        assertSame(james, matchMaker.findBestMatch(emma, fighters, new ArrayList<>()));
    }

    @Test
    public void scoreUsesWeightAndRecord(){
        ArrayList<FightRecord> records = new ArrayList<>();
        records.add(new FightRecord(james, emma, "Decision"));

        assertEquals(14.8, scorer.score(james, emma, records), 0.001);
        assertEquals(1, scorer.score(james, bruno, records), 0.001);
    }
}
