import controller.Manager;
import data.SampleData;
import java.util.Scanner;
import service.MatchMaker;
import service.RecordMatchScorer;

public class Main{
    public static void main(String[] args){
        SampleData data = new SampleData();
        MatchMaker matchMaker = new MatchMaker(new RecordMatchScorer());
        Scanner scanner = new Scanner(System.in);

        Manager manager = new Manager(scanner, data.getFighters(), data.getGyms(), data.getRecords(), matchMaker); // Initiate a Manager instance to handle the application, passing required paramters.
        manager.run();

        }
    }

