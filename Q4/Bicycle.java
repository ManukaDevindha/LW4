package Q4;

public class Bicycle {

    // Owner object
    private Owner owner;

    // No-Arg Constructor
    public Bicycle() {
        owner = new Owner();
    }

    // Parameterized Constructor
    public Bicycle(Owner owner) {
        this.owner = owner;
    }

    // Getter
    public Owner getOwner() {
        return owner;
    }

    // Setter
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}