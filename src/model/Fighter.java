package model;

public class Fighter extends User{
    private final String stance;
    private final String style;
    private final double weight;
    private Gym gym;

    public Fighter(String firstName, String lastName, int age, String stance, String style, double weight){
        super(firstName, lastName, age);
        if (stance == null || stance.trim().isEmpty()|| style == null || style.trim().isEmpty()){
            throw new IllegalArgumentException("Stance and style must not be blank.");
        }
        if (weight <= 0){
            throw new IllegalArgumentException("Enter valid number.");
        }
        this.stance = stance.trim();
        this.style = style.trim();
        this.weight = weight;
    }

    @Override
    public String getRole(){
        return "Fighter";
    }

    public String getStance(){
        return stance;
    }

    public String getStyle(){
        return style;
    }

    public double getWeight(){
        return weight;
    }

    public Gym getGym(){
        return gym;
    }

    public void setGym(Gym gym){
        this.gym = gym;
    }

    @Override
    public String toString(){
        String gymName = "No gym";
        if (this.gym != null){
            gymName = this.gym.getGymName();
        }
        return super.toString() + ", " + this.style + ", " + this.stance
                + ", " + gymName + ", " + this.weight + " kg";
    }
}
