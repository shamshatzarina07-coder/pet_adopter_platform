public class Main {
    public static void main(String[] args) {
        AdoptionPlatform platform = new AdoptionPlatform("Happy Paws");

        Pet rex   = new Pet("Rex", "Dog", 3);
        Pet luna  = new Pet("Luna", "Cat", 2);
        Pet bobby = new Pet("Bobby", "Dog");       // age defaults to 1
        platform.addPet(rex);
        platform.addPet(luna);
        platform.addPet(bobby);

        Adopter aigerim = new Adopter("Aigerim", "aigerim@mail.com");
        platform.registerAdopter(aigerim);

        System.out.println("Available pets:");
        for (Pet p : platform.getAvailablePets()) {
            System.out.println("  " + p);
        }

        platform.adopt(aigerim, rex);
        System.out.println("\nAfter adoption: " + aigerim);

        System.out.println("\nAvailable dogs:");
        for (Pet p : platform.findBySpecies("dog")) {
            System.out.println("  " + p);
        }

        try {
            platform.adopt(aigerim, rex);          // already adopted
        } catch (IllegalStateException e) {
            System.out.println("\nRejected: " + e.getMessage());
        }
    }
}
