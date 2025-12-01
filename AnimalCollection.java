/*
 * Written by Akshith Karanam
 */

public class AnimalCollection {
    
	
	private Animal[] animals;
    public static final int def_size = 100;
    private int count;

    // Default constructor
    public AnimalCollection() {
        animals = new Animal[def_size];
        count = 0;
    }

    // Adds an animal if there is space
    public void addAnimal(Animal a) {
        if (count < animals.length) 
        {
            animals[count++] = a;
        }
    }

    // Removes an animal by comparing equals
    public void removeAnimal(Animal a) {
        for (int i = 0; i < count; i++) {
            if (animals[i].equals(a)) {
                // then shift left
                for (int j = i; j < count -1; j++) {
                    animals[j] = animals[j + 1];
                } //remove a count
                animals[count - 1] = null;
                count--;
                break;
            }
        }
    	}

    // Prints all animals in the collection
    public void printAnimals() {
        for (int i = 0; i < count; i++) {
            System.out.println("----------------------");
            System.out.println(animals[i]);
        }
        if (count > 0) {
            System.out.println("----------------------");
        }
    }
}
