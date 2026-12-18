import java.util.ArrayList;
import java.util.List;

public class Adopter {

    public static final int MAX_PETS = 3;   // rule: one person can adopt up to 3 pets

    private String name;
    private String email;
    private final List<Pet> pets = new ArrayList<>();

    public Adopter(String name, String email) {
        setName(name);
        setEmail(email);
    }

    // getters
    public String getName()  { return name; }
    public String getEmail() { return email; }

    public List<Pet> getPets() {
        return new ArrayList<>(pets);       // copy: outside code cannot change our list
    }

    // setters with validation
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Adopter name must not be empty");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @");
        }
        this.email = email;
    }

    // behaviour
    public boolean canAdoptMore() {
        return pets.size() < MAX_PETS;
    }

    public void addPet(Pet pet) {
        if (!canAdoptMore()) {
            throw new IllegalStateException(name + " already has " + MAX_PETS + " pets");
        }
        pets.add(pet);
    }

    @Override
    public String toString() {
        return name + " <" + email + "> pets: " + pets.size();
    }
}
