package pl.vistula.exercises8;

public class Main {
    public static void main(String[] args) {
        Animal[] animal = new Animal[3];
        animal[0] = new Dog("Butkus", 5, 15, "Carnivora", "Mastiff");
        animal[1] = new Pigeon("Pablo", 2, 1, "Grey", "Spain");
        animal[2] = new Blowfish("Nemo", 1, 3, "Blue", 10);

        AnimalBehavior[] animalBehavior = new AnimalBehavior[3];
        animalBehavior[0] = (AnimalBehavior) animal[0];
        animalBehavior[1] = (AnimalBehavior) animal[1];
        animalBehavior[2] = (AnimalBehavior) animal[2];

        animalBehavior[0].sleep();
        animalBehavior[1].sleep();
        animalBehavior[2].sleep();

        for (Animal a : animal) {
            ((AnimalMove) a).move(a);
        }

        for (Animal a : animal) {
            AnimalName.name(a.getName());
        }
    }
}
