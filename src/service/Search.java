package service;

import java.util.ArrayList;
import model.FightRecord;
import model.Fighter;
import model.Gym;

public class Search{
    public static ArrayList<Fighter> searchFighters(ArrayList<Fighter> fighters, String input){

        String searchText = input.trim().toLowerCase();

        ArrayList<Fighter> results = new ArrayList<>();

        for (Fighter fighter : fighters){
            if (fighter.getFullName().toLowerCase().contains(searchText) || fighter.getStance().toLowerCase().contains(searchText) || fighter.getStyle().toLowerCase().contains(searchText)){
                results.add(fighter);
            }
        }
        return results;
    }

    public static ArrayList<FightRecord> searchRecords(ArrayList<FightRecord> records, String input){

        String searchText = input.trim().toLowerCase();

        ArrayList<FightRecord> results = new ArrayList<>();

        for (FightRecord fight : records){
            if (fight.getWinner().getFullName().toLowerCase().contains(searchText) || fight.getLoser().getFullName().toLowerCase().contains(searchText)){
                results.add(fight);
            }
        }
        return results;
    }

    public static Fighter getFighterById(ArrayList<Fighter> fighters, int id){
        for (Fighter fighter : fighters){
            if (fighter.getUserId() == id){
                return fighter;
            }
        }
        return null;
    }

    public static Gym getGymById(ArrayList<Gym> gyms, int id){
        for (Gym gym : gyms){
            if (gym.getGymId() == id){
                return gym;
            }
        }
        return null;
    }
}
