package pl.vistula.exercises8;

public class Dog extends Mammal implements AnimalBehavior, AnimalMove {
    private String breed;

    public Dog(String name, int age, int weight, String order, String breed) {
        super(name, age, weight, order);
        this.breed = breed;
    }

    @Override
    public void getVoice() {
        System.out.println("Dog barks");
    }

    @Override
    public void eat(String foodName) {
        System.out.println("Dog eats " + foodName);
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping...");
    }

    @Override
    public void move(Animal a) {
        System.out.println("Dog runs on four legs");
    }
}
