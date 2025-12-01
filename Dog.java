/*
 * Written by Akshith Karanam
 */


public class Dog extends Animal {
    private int energyLevel; // 0 - 100

    public Dog() {
        super();
        this.energyLevel = 50;
    }

    public Dog(String name, double weight, int energyLevel) {
        super(name, weight);
        setEnergyLevel(energyLevel);
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(int energyLevel) {
        if (energyLevel >= 0 && energyLevel <= 100) {
            this.energyLevel = energyLevel;
        } 
        else 
        {
            this.energyLevel = 50;
        }
    }

    public boolean equals(Dog other) {
        return super.equals(other) && this.energyLevel == other.energyLevel;
    }

    public String toString() {
        return super.toString() + "\nEnergy level: " + energyLevel;
    }
}
