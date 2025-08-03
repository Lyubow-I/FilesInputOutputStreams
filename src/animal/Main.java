package animal;

public class Main {
    public static void main(String[] args) {
        AnimalCollection animalCollection = new AnimalCollection();

        animalCollection.addAnimal("Лев");
        animalCollection.addAnimal("Тигр");
        animalCollection.addAnimal("Медведь");

        animalCollection.displayAnimals();

        String removedAnimal = animalCollection.removeAnimal();
        System.out.println("Удалено животное: " + removedAnimal);

        animalCollection.displayAnimals();
    }
}
