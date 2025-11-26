package pl.vistula.exercises8;

public class Fish extends Animal {
    private String scaleColor;

    public Fish(String name, int age, int weight, String scaleColor) {
        super(name, age, weight);
        this.scaleColor = scaleColor;
    }

    @Override
    public void eat(String foodName) {
        System.out.println("Fish eats " + foodName);
    }

    @Override
    public void getVoice() {
        System.out.println("Fish makes no sound");
    }
}
