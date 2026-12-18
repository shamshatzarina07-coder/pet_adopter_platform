import java.util.ArrayList;
import java.util.List;

public class AdoptionPlatform {

    private final String name;
    private final List<Pet> pets = new ArrayList<>();
    private final List<Adopter> adopters = new ArrayList<>();

    public AdoptionPlatform(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Platform name must not be empty");
        }
        this.name = name;
    }

    public String getName() { return name; }

    public void addPet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet must not be null");
        }
        pets.add(pet);
    }

    public void registerAdopter(Adopter adopter) {
        if (adopter == null) {
            throw new IllegalArgumentException("Adopter must not be null");
        }
        adopters.add(adopter);
    }

    public List<Pet> getAvailablePets() {
        List<Pet> result = new ArrayList<>();
        for (Pet p : pets) {
            if (!p.isAdopted()) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Pet> findBySpecies(String species) {
        List<Pet> result = new ArrayList<>();
        for (Pet p : getAvailablePets()) {
            if (p.getSpecies().equalsIgnoreCase(species)) {
                result.add(p);
            }
        }
        return result;
    }

    // main business rule: check everything first, then change state
    public void adopt(Adopter adopter, Pet pet) {
        if (!adopters.contains(adopter)) {
            throw new IllegalStateException("Adopter is not registered");
        }
        if (!pets.contains(pet)) {
            throw new IllegalStateException("Pet is not on this platform");
        }
        if (pet.isAdopted()) {
            throw new IllegalStateException(pet.getName() + " is already adopted");
        }
        if (!adopter.canAdoptMore()) {
            throw new IllegalStateException(adopter.getName() + " reached the pet limit");
        }
        pet.markAdopted();
        adopter.addPet(pet);
    }
}
