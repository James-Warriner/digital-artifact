package model;

public class Coach extends User{
    private final Gym gym;

    public Coach(String firstName, String lastName, int age, Gym gym){
        super(firstName, lastName, age);
        if (gym == null){
            throw new IllegalArgumentException("A coach must have a gym."); // Error if no gym is assigned to a coach
        }
        this.gym = gym;
    }

    @Override
    public String getRole(){
        return "Coach";
    }

    public Gym getGym(){
        return gym;
    }
}
