import data.SampleData;
import model.FightRecord;
import model.Fighter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SampleDataTest{
    @Test
    public void sampleFightersHaveGymsFromTheGymList(){
        SampleData data = new SampleData();

        assertEquals(7, data.getFighters().size());
        assertEquals(3, data.getGyms().size());
        for (Fighter fighter : data.getFighters()){
            assertTrue(data.getGyms().contains(fighter.getGym()));
        }
    }

    @Test
    public void sampleResultsUseFightersFromTheFighterList(){
        SampleData data = new SampleData();

        assertEquals(10, data.getRecords().size());
        for (FightRecord record : data.getRecords()){
            assertTrue(data.getFighters().contains(record.getWinner()));
            assertTrue(data.getFighters().contains(record.getLoser()));
            assertNotSame(record.getWinner(), record.getLoser());
        }
    }
}
