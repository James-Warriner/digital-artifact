package model;

//class that represents a fighter, child of user class
public class Fighter extends User{
    private final String stance; // stance is non modifiable
    private final String style; // style is non modifiable
    private final double weight; // weight is non modifiable
    private Gym gym;

    public Fighter(String firstName, String lastName, int age, String stance, String style, double weight){
        super(firstName, lastName, age); // create parent user object
        if (stance == null || stance.trim().isEmpty()|| style == null || style.trim().isEmpty()){
            throw new IllegalArgumentException("Stance and style must not be blank."); // handle inputs
        }
        if (weight <= 0){
            throw new IllegalArgumentException("Enter valid number.");
        }
        this.stance = stance.trim(); // remove whitespace
        this.style = style.trim();
        this.weight = weight;
    }

    @Override // replace parent default getRole() method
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

    @Override // replace default toString() method
    public String toString(){
        String gymName = "No gym";
        if (this.gym != null){
            gymName = this.gym.getGymName();
        }
        return super.toString() + ", " + this.style + ", " + this.stance
                + ", " + gymName + ", " + this.weight + " kg"; // returns the user attributes with super, plus fighter specific attributes
    }
}
