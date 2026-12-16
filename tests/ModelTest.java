import model.Coach;
import model.FightRecord;
import model.Fighter;
import model.Gym;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ModelTest{
    private Fighter james = new Fighter("James", "Warriner", 20, "Orthodox", "Kickboxing", 75);
    private Fighter emma = new Fighter("Emma", "Tagi", 19, "Orthodox", "Kickboxing", 59);

    @Test
    public void getFighterDetails(){
        assertEquals("James Warriner", james.getFullName());
        assertEquals("Orthodox", james.getStance());
        assertEquals("Kickboxing", james.getStyle());
        assertEquals(75, james.getWeight(), 0.001);
        assertNotEquals(james.getUserId(), emma.getUserId());
    }

    @Test
    public void joinGym(){
        Gym gym = new Gym("York Syndicate", "1 Test Address, York");

        james.setGym(gym);

        assertSame(gym, james.getGym());
    }

    @Test
    public void getUserRoles(){
        Gym gym = new Gym("York Syndicate", "1 Test Address, York");
        Coach coach = new Coach("Bruno", "Warriner", 27, gym);

        assertEquals("Fighter", james.getRole());
        assertEquals("Coach", coach.getRole());
    }

    @Test
    public void getFightResult(){
        FightRecord record = new FightRecord(james, emma, "Decision");

        assertSame(james, record.getWinner());
        assertSame(emma, record.getLoser());
        assertEquals("Decision", record.getWinBy());
    }

    @Test
    public void rejectNegativeWeight(){
        assertThrows(IllegalArgumentException.class,
                () -> new Fighter("James", "Warriner", 20, "Orthodox", "Kickboxing", -1));
    }

    @Test
    public void rejectSelfFight(){
        assertThrows(IllegalArgumentException.class, () -> new FightRecord(james, james, "Decision"));
    }
}
