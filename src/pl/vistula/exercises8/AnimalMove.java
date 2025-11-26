package pl.vistula.exercises8;

public interface AnimalMove {
    default void move(Animal a) {
        System.out.println(a.getName() + " is moving...");
    }
}
