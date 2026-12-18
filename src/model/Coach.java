package model;

// class that represents a coach, child of user.
public class Coach extends User{
    private final Gym gym; // gym doesn't change with current implementation so using final to make non-modifiable.

    public Coach(String firstName, String lastName, int age, Gym gym){
        super(firstName, lastName, age); // construct user with arguments provided by Coach initialisation.
        if (gym == null){
            throw new IllegalArgumentException("A coach must have a gym."); // Error if no gym is assigned to a coach
        }
        this.gym = gym;
    }

    @Override //replace user default getRole() method
    public String getRole(){
        return "Coach";
    }

    public Gym getGym(){
        return gym;
    }
}
