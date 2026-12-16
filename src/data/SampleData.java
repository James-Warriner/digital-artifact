package data;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;
import model.Gym;

public class SampleData{
    private final ArrayList<Fighter> fighters = new ArrayList<>();
    private final ArrayList<Gym> gyms = new ArrayList<>();
    private final ArrayList<FightRecord> records = new ArrayList<>();

    public SampleData(){
        // sample gyms
        Gym yorkSyndicate = new Gym("York Syndicate", "1 Test Address, York");
        Gym dnaMMA = new Gym("DNA MMA", "2 Test Address, York");
        Gym sbg = new Gym("SBG", "3 Test Address, York");
        gyms.add(yorkSyndicate);
        gyms.add(dnaMMA);
        gyms.add(sbg);
        // sample fighters
        Fighter conor = new Fighter("Conor", "McGregor", 32, "Southpaw", "Boxer", 70);
        Fighter khabib = new Fighter("Khabib", "Nurmagomedov", 32, "Orthodox", "Wrestler", 70);
        Fighter dustin = new Fighter("Dustin", "Poirier", 31, "Southpaw", "Boxer", 71);
        Fighter justin = new Fighter("Justin", "Gaethje", 32, "Orthodox", "Kickboxer", 70);
        Fighter charles = new Fighter("Charles", "Oliveira", 31, "Orthodox", "Grappler", 70);
        Fighter islam = new Fighter("Islam", "Makhachev", 29, "Southpaw", "Sambo", 71);
        Fighter tony = new Fighter("Tony", "Ferguson", 36, "Switch", "Mixed Martial Artist", 70);

        fighters.add(conor);
        fighters.add(khabib);
        fighters.add(dustin);
        fighters.add(justin);
        fighters.add(charles);
        fighters.add(islam);
        fighters.add(tony);

        // Randomise gym assignments, allows more sample data to be added without manually assigning gyms
        for (Fighter fighter : fighters){
            int rand = (int)(Math.random() * gyms.size());
            fighter.setGym(gyms.get(rand));
        }

        // Create fight result records
        records.add(new FightRecord(khabib, conor, "Submission"));
        records.add(new FightRecord(khabib, dustin, "Submission"));
        records.add(new FightRecord(khabib, justin, "Submission"));
        records.add(new FightRecord(dustin, conor, "TKO"));
        records.add(new FightRecord(conor, tony, "Decision"));
        records.add(new FightRecord(justin, tony, "TKO"));
        records.add(new FightRecord(charles, justin, "Submission"));
        records.add(new FightRecord(charles, dustin, "Submission"));
        records.add(new FightRecord(islam, charles, "Submission"));
        records.add(new FightRecord(tony, islam, "Decision"));
    }

    public ArrayList<Fighter> getFighters(){
        return fighters;
    }

    public ArrayList<Gym> getGyms(){
        return gyms;
    }

    public ArrayList<FightRecord> getRecords(){
        return records;
    }
}
