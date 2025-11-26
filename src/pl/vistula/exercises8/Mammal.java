package pl.vistula.exercises8;

public class Mammal extends Animal {
    private String order;

    public Mammal(String name, int age, int weight, String order) {
        super(name, age, weight);
        this.order = order;
    }

    @Override
    public void eat(String foodName) {
        System.out.println("Mammal eats " + foodName);
    }

    @Override
    public void getVoice() {
        System.out.println("Mammal makes sound");
    }
}
