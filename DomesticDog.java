/*
 * Written by Akshith Karanam
 */

public class DomesticDog extends Dog {
    private String type; 

    public DomesticDog() {
        super();
        this.type = "golden retriever";
    }

    public DomesticDog(String name, double weight, int energyLevel, String type) {
        super(name, weight, energyLevel);
        setType(type);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type != null && (type.equalsIgnoreCase("golden retriever") || type.equalsIgnoreCase("terrier") || type.equalsIgnoreCase("husky") || type.equalsIgnoreCase("mutt"))) {
            this.type = type.toLowerCase();
        } 
        else 
        {
            this.type = "golden retriever";
        }
    }

    public boolean equals(DomesticDog other) {
        return super.equals(other) && this.type.equalsIgnoreCase(other.type);
    }

    public String toString() {
        return super.toString() + "\nType: " + type;
    }
}
