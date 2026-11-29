package model;

public class Gym{
    private static int nextId = 1;
    private final int gymId;
    private final String gymName;
    private final String address;

    public Gym(String gymName, String address){
        if (gymName == null || gymName.trim().isEmpty()
                || address == null || address.trim().isEmpty()){
            throw new IllegalArgumentException("Gym name and address must not be blank.");
        }
        this.gymId = nextId++;
        this.gymName = gymName.trim();
        this.address = address.trim();
    }

    public int getGymId(){
        return gymId;
    }

    public String getGymName(){
        return gymName;
    }

    public String getGymAddress(){
        return address;
    }
}
