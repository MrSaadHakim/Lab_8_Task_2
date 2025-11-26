package pl.vistula.exercises8;

public class Pigeon extends Bird implements AnimalBehavior, AnimalMove {
    private String species;

    public Pigeon(String name, int age, int weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    @Override
    public void getVoice() {
        System.out.println("Pigeon coos");
    }

    @Override
    public void eat(String foodName) {
        System.out.println("Pigeon eats " + foodName);
    }

    @Override
    public void sleep() {
        System.out.println("Pigeon sleeps on a branch...");
    }

    @Override
    public void move(Animal a) {
        System.out.println("Pigeon flies in the sky");
    }
}
