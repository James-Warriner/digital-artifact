public class Fighter extends User{
    private final String stance;
    private final String style;
    private final double weight;

    public Fighter(String firstName, String lastName, int age, String stance, String style, double weight){
        super(firstName, lastName, age);
        this.stance = stance;
        this.style = style;
        this.weight = weight;
    }

    public String toString(){
        return getFullName() + ", " + getAge() + ", " + style + ", " + stance + ", " + weight + " kg";
    }
}
