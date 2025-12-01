/*
 * Written by Akshith Karanam
 */


public class Animal {
    private String name;
    private double weight;

    // Default constructor 
    public Animal() {
        this.name = "none";
        this.weight = 1.0;
    }

    // Parameter constructor 
    public Animal(String name, double weight) {
        setName(name);
        setWeight(weight);
    }

    // Accessor (Getters) Methods
    public String getName() {
        return name;
    }

    // Accessor 
    public double getWeight() {
        return weight;
    }

    // Mutators (Updaters) 
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            this.name = "none";
        }
    }

    public void setWeight(double weight) {
        if (weight > 0) {
            this.weight = weight;
        } else {
            this.weight = 1.0;
        }
    }

    // Equals method to compare animals
    public boolean equals(Animal other) {
        return other != null &&
               this.name.equalsIgnoreCase(other.name) &&
               this.weight == other.weight;
    }

    // toString methods to return all the info.
    public String toString() {
        return "Name: " + name + "\nWeight: " + weight;
    }
}
