package model;

// class that represents user. Abstract so only Fighter and Coach objects can create an instance of a User.
public abstract class User{
    // ID created for fighters and coaches, shared across all instances
    private static int nextId = 1;
    private final int userId;
    private final String firstName;
    private final String lastName;
    private final int age;

    protected User(String firstName, String lastName, int age){
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()){
            throw new IllegalArgumentException("Populate names.");
        }
        if (age <= 0){
            throw new IllegalArgumentException("Age must be positive");
        }
        this.userId = nextId++; // increment id
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.age = age;
    }

    public int getUserId(){
        return userId;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }

    public int getAge(){
        return age;
    }

    @Override // Replace default toString() method
    public String toString(){
        return this.getRole() + ": " + this.getFullName() + " (ID " + this.userId + ")";
    }

    // getRole() can only be created by child classes.
    public abstract String getRole();
}
