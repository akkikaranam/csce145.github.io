/*
 * Written by Akshith Karanam
 */

public class HouseCat extends Cat {
    private String type; 

    public HouseCat() {
        super();
        this.type = "short hair";
    }

    public HouseCat(String name, double weight, String mood, String type) {
        super(name, weight, mood);
        setType(type);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type != null && (type.equalsIgnoreCase("short hair") || type.equalsIgnoreCase("ragdoll") || type.equalsIgnoreCase("sphinx") || type.equalsIgnoreCase("scottish fold"))) {
            this.type = type.toLowerCase();
        } 
        else 
        {
            this.type = "short hair";
        }
    }

    public boolean equals(HouseCat other) {
        return super.equals(other) && this.type.equalsIgnoreCase(other.type);
    }

    public String toString() {
        return super.toString() + "\nType: " + type;
    }
}
