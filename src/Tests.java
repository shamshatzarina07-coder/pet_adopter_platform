// Simple test runner: no libraries needed. Run with: java Tests
public class Tests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + testName);
        } else {
            failed++;
            System.out.println("FAIL  " + testName);
        }
    }

    // true if running the code throws the expected exception type
    private static boolean throwsError(Class<? extends Exception> type, Runnable code) {
        try {
            code.run();
            return false;
        } catch (Exception e) {
            return type.isInstance(e);
        }
    }

    public static void main(String[] args) {
        // ---- Pet ----
        Pet p = new Pet("Rex", "Dog", 3);
        check("Pet constructor sets fields",
                p.getName().equals("Rex") && p.getSpecies().equals("Dog") && p.getAge() == 3);
        check("New pet is available", !p.isAdopted());
        check("Short constructor defaults age to 1", new Pet("Tom", "Cat").getAge() == 1);
        check("Pet ids are unique", new Pet("A", "Cat").getId() != new Pet("B", "Cat").getId());
        check("Empty name rejected",
                throwsError(IllegalArgumentException.class, () -> new Pet(" ", "Dog", 2)));
        check("Negative age rejected",
                throwsError(IllegalArgumentException.class, () -> new Pet("X", "Dog", -1)));
        check("Age over 30 rejected",
                throwsError(IllegalArgumentException.class, () -> p.setAge(31)));
        p.markAdopted();
        check("markAdopted changes state", p.isAdopted());
        check("Adopting twice rejected",
                throwsError(IllegalStateException.class, () -> p.markAdopted()));

        // ---- Adopter ----
        check("Email without @ rejected",
                throwsError(IllegalArgumentException.class, () -> new Adopter("Ann", "annmail.com")));
        Adopter ann = new Adopter("Ann", "ann@mail.com");
        check("New adopter has no pets", ann.getPets().isEmpty());
        ann.getPets().add(new Pet("Hack", "Dog"));
        check("getPets returns a copy (encapsulation)", ann.getPets().isEmpty());

        // ---- Platform ----
        AdoptionPlatform platform = new AdoptionPlatform("Test");
        Pet dog = new Pet("Dog1", "Dog", 2);
        Pet cat = new Pet("Cat1", "Cat", 4);
        platform.addPet(dog);
        platform.addPet(cat);
        platform.registerAdopter(ann);

        check("Two pets available", platform.getAvailablePets().size() == 2);
        check("findBySpecies ignores case", platform.findBySpecies("dOg").size() == 1);

        platform.adopt(ann, dog);
        check("Adopted pet is marked", dog.isAdopted());
        check("Adopter owns the pet", ann.getPets().contains(dog));
        check("Adopted pet leaves available list", platform.getAvailablePets().size() == 1);
        check("Same pet cannot be adopted again",
                throwsError(IllegalStateException.class, () -> platform.adopt(ann, dog)));

        Adopter stranger = new Adopter("Bob", "bob@mail.com");
        check("Unregistered adopter rejected",
                throwsError(IllegalStateException.class, () -> platform.adopt(stranger, cat)));

        // pet limit
        AdoptionPlatform big = new AdoptionPlatform("Big");
        Adopter max = new Adopter("Max", "max@mail.com");
        big.registerAdopter(max);
        Pet[] many = new Pet[4];
        for (int i = 0; i < many.length; i++) {
            many[i] = new Pet("P" + i, "Dog");
            big.addPet(many[i]);
        }
        for (int i = 0; i < Adopter.MAX_PETS; i++) {
            big.adopt(max, many[i]);
        }
        check("Pet limit enforced",
                throwsError(IllegalStateException.class, () -> big.adopt(max, many[3])));
        check("Rejected pet stays available", !many[3].isAdopted());

        System.out.println("\nPassed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }
}
