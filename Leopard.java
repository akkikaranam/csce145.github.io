/*
 * Written by Akshith Karanam
 */

public class Leopard extends Cat {
    private int spots; 

    public Leopard() {
        super();
        this.spots = 1;
    }

    public Leopard(String name, double weight, String mood, int spots) {
        super(name, weight, mood);
        setSpots(spots);
    }

    public int getSpots() {
        return spots;
    }

    public void setSpots(int spots) {
        if (spots >= 1) {
            this.spots = spots;
        } 
        else 
        {
            this.spots = 1;
        }
    }

    public boolean equals(Leopard other) {
        return super.equals(other) && this.spots == other.spots;
    }

    public String toString() {
        return super.toString() + "\nNumber of Spots: " + spots;
    }
}
