/*
 * Written by Akshith Karanam
 */

public class Cat extends Animal {
    private String mood; 

    public Cat() {
        super();
        this.mood = "sleepy";
    }

    public Cat(String name, double weight, String mood) {
        super(name, weight);
        setMood(mood);
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        if (mood != null && (mood.equalsIgnoreCase("sleepy") || mood.equalsIgnoreCase("playful") || mood.equalsIgnoreCase("hungry"))) {
            this.mood = mood.toLowerCase();
        } 
        else 
        {
            this.mood = "sleepy";
        }
    }

    public boolean equals(Cat other) {
        return super.equals(other) && this.mood.equalsIgnoreCase(other.mood);
    }

    public String toString() {
        return super.toString() + "\nMood: " + mood;
    }
}
