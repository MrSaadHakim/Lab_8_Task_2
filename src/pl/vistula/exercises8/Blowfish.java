package pl.vistula.exercises8;

public class Blowfish extends Fish implements AnimalBehavior, AnimalMove {
    private int diameter;

    public Blowfish(String name, int age, int weight, String scaleColor, int diameter) {
        super(name, age, weight, scaleColor);
        this.diameter = diameter;
    }

    @Override
    public void getVoice() {
        System.out.println("Blowfish doesn’t make sound");
    }

    @Override
    public void eat(String foodName) {
        System.out.println("Blowfish eats " + foodName);
    }

    @Override
    public void sleep() {
        System.out.println("Blowfish is sleeping under water...");
    }

    @Override
    public void move(Animal a) {
        System.out.println("Blowfish swims slowly");
    }
}
