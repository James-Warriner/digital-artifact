import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;
import model.Gym;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import service.Search;

public class SearchTest{
    private Fighter james = new Fighter("James", "Warriner", 20, "Orthodox", "Kickboxing", 75);
    private Fighter emma = new Fighter("Emma", "Tagi", 19, "Orthodox", "Kickboxing", 59);

    
    @Test
    public void searchByName(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);
        fighters.add(emma);

        ArrayList<Fighter> results = Search.searchFighters(fighters, " jAmEs ");

        assertEquals(1, results.size());
        assertSame(james, results.get(0));
    }

    @Test
    public void searchByStance(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);

        assertSame(james, Search.searchFighters(fighters, "orthodox").get(0));
    }

    @Test
    public void searchByStyle(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(emma);

        assertSame(emma, Search.searchFighters(fighters, "kickboxing").get(0));
    }

    @Test
    public void searchWithNoMatch(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);

        assertTrue(Search.searchFighters(fighters, "unknown").isEmpty());
    }

    @Test
    public void findFighterById(){
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(james);

        assertSame(james, Search.getFighterById(fighters, james.getUserId()));
        assertNull(Search.getFighterById(fighters, -1));
    }

    @Test
    public void findGymById(){
        Gym gym = new Gym("York Syndicate", "1 Test Address, York");
        ArrayList<Gym> gyms = new ArrayList<>();
        gyms.add(gym);

        assertSame(gym, Search.getGymById(gyms, gym.getGymId()));
        assertNull(Search.getGymById(gyms, -1));
    }

    @Test
    public void searchRecordsByWinnerOrLoser(){
        FightRecord record = new FightRecord(james, emma, "Decision");
        ArrayList<FightRecord> records = new ArrayList<>();
        records.add(record);

        assertSame(record, Search.searchRecords(records, " JAMES ").get(0));
        assertSame(record, Search.searchRecords(records, " eMmA ").get(0));
    }

    @Test
    public void searchRecordsWithNoMatch(){
        ArrayList<FightRecord> records = new ArrayList<>();
        records.add(new FightRecord(james, emma, "Decision"));

        assertTrue(Search.searchRecords(records, "unknown").isEmpty());
    }
}
