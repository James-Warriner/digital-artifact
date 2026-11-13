import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Fighter> fighters = new ArrayList<>();

    public static void main(String[] args){
        System.out.println("Welcome to MMA Central");
        while (true){
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 0:
                    System.out.println("Leaving app");
                    return;
                case 1:
                    createFighter();
                    break;
                case 2:
                    displayFighters();
                    break;
                default:
                    System.out.println("Choose a valid option");
            }
        }
    }

    private static void printMenu(){
        System.out.println("1. Create fighter");
        System.out.println("2. View fighters");
        System.out.println("0. Exit");
    }

    private static void createFighter(){
        System.out.println("First name:");
        String firstName = scanner.nextLine();
        System.out.println("Last name:");
        String lastName = scanner.nextLine();
        System.out.println("Age:");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.println("Stance:");
        String stance = scanner.nextLine();
        System.out.println("Style:");
        String style = scanner.nextLine();
        System.out.println("Weight in kilograms:");
        double weight = Double.parseDouble(scanner.nextLine());
        fighters.add(new Fighter(firstName, lastName, age, stance, style, weight));
        System.out.println("Fighter created");
    }

    private static void displayFighters(){
        if (fighters.isEmpty()){
            System.out.println("No fighters added yet");
        }
        for (Fighter fighter : fighters){
            System.out.println(fighter);
        }
    }
}
