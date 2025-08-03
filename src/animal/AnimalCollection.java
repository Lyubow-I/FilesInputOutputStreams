package animal;

import java.util.ArrayList;
import java.util.List;

public class AnimalCollection {
    private final List<String> animals;

    public AnimalCollection() {
        this.animals = new ArrayList<>();
    }

    public void addAnimal(String animal) {
        animals.addFirst(animal);
    }

    public String removeAnimal() {
        if (animals.isEmpty()) {
            return null;
        }
        return animals.removeLast();
    }

    public void displayAnimals() {
        if (animals.isEmpty()) {
            System.out.println("Коллекция пуста");
        } else {
            System.out.println("Животные в коллекции: " + animals);
        }
    }
}
