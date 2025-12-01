/*
 * Written by Akshith Karanam
 */

public class Wolf extends Dog {
    private String packLeaderName;

    public Wolf() {
        super();
        this.packLeaderName = "none";
    }

    public Wolf(String name, double weight, int energyLevel, String packLeaderName) {
        super(name, weight, energyLevel);
        setPackLeaderName(packLeaderName);
    }

    public String getPackLeaderName() {
        return packLeaderName;
    }

    public void setPackLeaderName(String packLeaderName) {
        if (packLeaderName != null && !packLeaderName.isEmpty()) {
            this.packLeaderName = packLeaderName;
        } 
        else 
        {
            this.packLeaderName = "none";
        }
    }

    public boolean equals(Wolf other) {
        return super.equals(other) && this.packLeaderName.equalsIgnoreCase(other.packLeaderName);
    }

    public String toString() {
        return super.toString() + "\nPackleader name: " + packLeaderName;
    }
}
