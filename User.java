public abstract class User{
    private final String firstName;
    private final String lastName;
    private final int age;

    public User(String firstName, String lastName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }

    public int getAge(){
        return age;
    }
}
