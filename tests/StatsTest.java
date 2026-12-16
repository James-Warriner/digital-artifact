import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import service.Stats;

public class StatsTest{
    private Fighter james = new Fighter("James", "Warriner", 20, "Orthodox", "Kickboxing", 75);
    private Fighter emma = new Fighter("Emma", "Tagi", 19, "Orthodox", "Kickboxing", 59);

    @Test
    public void countWins(){
        ArrayList<FightRecord> records = new ArrayList<>();
        records.add(new FightRecord(james, emma, "Decision"));
        records.add(new FightRecord(james, emma, "Submission"));

        assertEquals(2, Stats.getFighterWins(records, james));
        assertEquals(0, Stats.getFighterWins(records, emma));
    }

    @Test
    public void countLosses(){
        ArrayList<FightRecord> records = new ArrayList<>();
        records.add(new FightRecord(james, emma, "Decision"));

        assertEquals(1, Stats.getFighterLosses(records, emma));
        assertEquals(0, Stats.getFighterLosses(records, james));
    }

    @Test
    public void noFightsMeansNoWinsOrLosses(){
        ArrayList<FightRecord> records = new ArrayList<>();

        assertEquals(0, Stats.getFighterWins(records, james));
        assertEquals(0, Stats.getFighterLosses(records, james));
    }
}
