public class Pet {

    private static int nextId = 1;          // shared counter for unique ids

    private final int id;                   // never changes
    private String name;
    private String species;
    private int age;
    private boolean adopted;

    // full constructor
    public Pet(String name, String species, int age) {
        this.id = nextId++;
        setName(name);
        setSpecies(species);
        setAge(age);
        this.adopted = false;
    }

    // constructor chaining: unknown age -> assume 1 year
    public Pet(String name, String species) {
        this(name, species, 1);
    }

    // getters
    public int getId()          { return id; }
    public String getName()     { return name; }
    public String getSpecies()  { return species; }
    public int getAge()         { return age; }
    public boolean isAdopted()  { return adopted; }

    // setters with validation
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pet name must not be empty");
        }
        this.name = name;
    }

    public void setSpecies(String species) {
        if (species == null || species.isBlank()) {
            throw new IllegalArgumentException("Species must not be empty");
        }
        this.species = species;
    }

    public void setAge(int age) {
        if (age < 0 || age > 30) {
            throw new IllegalArgumentException("Age must be between 0 and 30");
        }
        this.age = age;
    }

    // behaviour
    public void markAdopted() {
        if (adopted) {
            throw new IllegalStateException(name + " is already adopted");
        }
        adopted = true;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + species + ", " + age + "y, "
                + (adopted ? "adopted" : "available") + ")";
    }
}
