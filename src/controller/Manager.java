package controller;

import java.util.ArrayList;
import java.util.Scanner;
import model.FightRecord;
import model.Fighter;
import model.Gym;
import service.MatchMaker;
import service.Search;

public class Manager{
    private final Scanner scanner;
    private final ArrayList<Fighter> fighters;
    private final ArrayList<Gym> gyms;
    private final ArrayList<FightRecord> records;
    private final MatchMaker matchMaker;

    public Manager(Scanner scanner, ArrayList<Fighter> fighters, ArrayList<Gym> gyms, ArrayList<FightRecord> records, MatchMaker matchMaker){
        this.scanner = scanner;
        this.fighters = fighters;
        this.gyms = gyms;
        this.records = records;
        this.matchMaker = matchMaker;
    }

    public void run(){
        System.out.println("Welcome to MMA Central. You must register as a fighter to start");
        Fighter user = createFighter();
        System.out.println(user);

        //Runs until user exits
        while (true){
            printMenu();
            int choice = readNumber("Choose an option:", 0, 5);
            switch (choice){
                case 0:
                    System.out.println("Leaving app");
                    return;
                case 1:
                    searchFighters();
                    break;
                case 2:
                    findMatch(user);
                    break;
                case 3:
                    joinGym(user);
                    break;
                case 4:
                    addFightResult(user);
                    break;
                case 5:
                    searchRecords(records);
                    break;
            }
        }
    }

    // system menu
    private void printMenu(){
        System.out.println();
        System.out.println("1. Search fighters");
        System.out.println("2. Find a match");
        System.out.println("3. Join a gym");
        System.out.println("4. Add a fight result");
        System.out.println("5. Search fight records");
        System.out.println("0. Exit");
    }

    private void findMatch(Fighter user){
        Fighter match = matchMaker.findBestMatch(user, fighters, records); //Uses matchmaker service to find best fighter match

        if (match == null){
            System.out.println("No opponents available");
        } else{
            System.out.println(match);
        }
    }

    private Fighter createFighter(){
        String firstName = readText("First name:");
        String lastName = readText("Last Name:");
        int age = readNumber("Age:", 1, 120);
        String stance = readText("Stance:");
        String style = readText("Style:");
        double weight = readWeight();

        Fighter fighter = new Fighter(firstName, lastName, age, stance, style, weight);
        fighters.add(fighter);
        return fighter;
    }

    

    private void searchFighters(){
        String query = readText("Search by name, stance or style:");
        ArrayList<Fighter> results = Search.searchFighters(fighters, query);
        if (results.isEmpty()){
            System.out.println("No fighters found with that search");
        }
        for (Fighter fighter : results){
            System.out.println(fighter);
        }
    }


    private void joinGym(Fighter user){
        if (gyms.isEmpty()){
            System.out.println("No gyms available.");
            return;
        }
        for (Gym gym : gyms){
            System.out.println(gym.getGymId() + ". " + gym.getGymName()
                    + " - " + gym.getGymAddress());
        }
        
        int id = readNumber("Gym ID (0 to cancel):", 0, Integer.MAX_VALUE);

        if (id == 0){
            return;
        }

        Gym gym = Search.getGymById(gyms, id);

        if (gym != null){
            user.setGym(gym);
            System.out.println("Joined " + gym.getGymName());
        } else{
            System.out.println("Gym not found");
        }
    }

    private void addFightResult(Fighter user){

        if (this.fighters.size() < 2){
            System.out.println("No opponents available");
            return;
        }
        for (Fighter fighter : fighters){
            if (fighter.getUserId() != user.getUserId()){
                System.out.println(fighter);
            }
        }
        int id = readNumber("Opponent ID (0 to cancel):", 0, Integer.MAX_VALUE);
        if (id == 0){
            return;
        }
        Fighter opponent = Search.getFighterById(fighters, id);
        if (opponent == null || id == user.getUserId()){ // dont allow user to select themselves
            System.out.println("Choose a valid fighter");
            return;
        }
        int result = readNumber("Result: 1 if you won, 2 if opponent won:", 1, 2);
        String winBy = readText("Won by (eg KO, TKO, Submission):");
        Fighter winner;
        Fighter loser;
        if (result == 1){
            winner = user;
            loser = opponent;
        } else{
            winner = opponent;
            loser = user;
        }

        // Update fight records.
        records.add(new FightRecord(winner, loser, winBy));
        System.out.println("Fight result saved");
    }

    public void searchRecords(ArrayList<FightRecord> records){
        String searchText = readText("Enter search term");
        ArrayList<FightRecord> results = Search.searchRecords(records, searchText);

        if (results.isEmpty()){
            System.out.println("No fight records found with that search");
        }
        for (FightRecord record : results){
            System.out.println(record);
        }
    }

    private String readText(String prompt){
        while (true){
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()){
                return input;
            }
            System.out.println("Enter a value");
        }
    }

    private int readNumber(String prompt, int minimumVal, int maximumVal){
        while (true){
            try{
                int value = Integer.parseInt(readText(prompt));
                if (value >= minimumVal && value <= maximumVal){
                    return value;
                }
            } catch (NumberFormatException exception){
            }
            //retry prompt
            System.out.println("Enter a whole number between " + minimumVal
                    + " and " + maximumVal + ".");
        }
    }

    private double readWeight(){
        while (true){
            try{
                double weight = Double.parseDouble(readText("Weight in kilograms:"));
                // check weight is a valid Double
                if (Double.isFinite(weight) && weight > 0){
                    return weight;
                }
            } catch (NumberFormatException exception){
                // Ask when the number is not valid for weight
            }
            System.out.println("Weight must be a positive number");
        }
    }
}
