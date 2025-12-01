/*
 * Written by Akshith Karanam
 */
import java.util.Scanner;

public class AnimalCollectionFE {
    private static Scanner keyboard = new Scanner(System.in);
    private static AnimalCollection Collection = new AnimalCollection();

    public static void main(String[] args) {
        System.out.println("Welcome to the Animal Collection.....");

        int choice;
        do {
            System.out.println("Enter 1. To Add an Animal.");
            System.out.println("Enter 2. To Remove an Animal.");
            System.out.println("Enter 9. To Quit.");
            
            choice = keyboard.nextInt();
            keyboard.nextLine(); 

            if (choice == 1) {
                addAnimal();
                Collection.printAnimals();
            
            } 
            else if (choice == 2) {
                removeAnimal();
                Collection.printAnimals();
            } 
            else if (choice == 9) {
                System.out.println("Goodbye!");
                Collection.printAnimals();
            } 
            else 
            {
                System.out.println("Invalid option. Try again.");
            }

        } 
        
        while (choice != 9);
    }

    private static void addAnimal() {
        System.out.println("Please enter your animal");
        System.out.println(" '1. Animal'  '2. Cat'  '3. Dog'  '4. House Cat'  '5. Leopard'  '6. Domestic Dog'  '7. Wolf' ");
        int type = keyboard.nextInt();
        keyboard.nextLine(); 

        Animal a = null;
        //Depending on the choice, the program returns the respective animals' information
        if (type == 1) {
            a = new Animal(getName(), getWeight());
        
        } 
        else if (type == 2) {
            a = new Cat(getName(), getWeight(), getMood());
        } 
        else if (type == 3) {
            a = new Dog(getName(), getWeight(), getEnergyLevel());
        } 
        else if (type == 4) {
            a = new HouseCat(getName(), getWeight(), getMood(), getHouseCatType());
        } 
        else if (type == 5) {
            a = new Leopard(getName(), getWeight(), getMood(), getSpots());
        } 
        else if (type == 6) {
            a = new DomesticDog(getName(), getWeight(), getEnergyLevel(), getDogType());
        } 
        else if (type == 7) {
            a = new Wolf(getName(), getWeight(), getEnergyLevel(), getPackLeaderName());
        } 
        else 
        {
            System.out.println("Your choice has not been recognized");
        }

        if (a != null) {
        	Collection.addAnimal(a);
        }
    }

    private static void removeAnimal() {
        System.out.println("Enter the kind of Animal to remove:");
        System.out.println("1. Animal  2. Cat  3. Dog  4. House Cat  5. Leopard  6. Domestic Dog  7. Wolf");
        int type = keyboard.nextInt();
        keyboard.nextLine(); // consume newline

        Animal a = null;

        if (type == 1) {
            a = new Animal(getName(), getWeight());
        } else if (type == 2) {
            a = new Cat(getName(), getWeight(), getMood());
        } else if (type == 3) {
            a = new Dog(getName(), getWeight(), getEnergyLevel());
        } else if (type == 4) {
            a = new HouseCat(getName(), getWeight(), getMood(), getHouseCatType());
        } else if (type == 5) {
            a = new Leopard(getName(), getWeight(), getMood(), getSpots());
        } else if (type == 6) {
            a = new DomesticDog(getName(), getWeight(), getEnergyLevel(), getDogType());
        } else if (type == 7) {
            a = new Wolf(getName(), getWeight(), getEnergyLevel(), getPackLeaderName());
        } else {
            System.out.println("Invalid type selected.");
        }

        if (a != null) {
        	Collection.removeAnimal(a);
        }
    }

    //Helper methods
    private static String getName() {
        System.out.println("Please enter the animal's name:");
        return keyboard.nextLine();
    }

    private static double getWeight() {
        System.out.println("Please enter the animal's weight:");
        return keyboard.nextDouble();
    }

    private static String getMood() {
        keyboard.nextLine(); // consume newline
        System.out.println("Please enter the cat's mood 'sleepy', 'playful', 'hungry': ");
        return keyboard.nextLine();
    }

    private static int getEnergyLevel() {
        System.out.println("Please enter the dog's energy level '(0-100)': ");
        return keyboard.nextInt();
    }

    private static String getHouseCatType() {
        keyboard.nextLine(); 
        System.out.println("Please enter the hosue cat's type 'short hair', 'ragdoll', 'sphinx', 'scottish fold': ");
        return keyboard.nextLine();
    }

    private static int getSpots() {
        System.out.println("Please enter the Leopard's number of spots '(>=1)': ");
        return keyboard.nextInt();
    }

    private static String getDogType() {
        keyboard.nextLine(); 
        System.out.println("Enter the Domestic Dog's Type. 'retriever', 'terrier', 'husky', 'mutt': ");
        return keyboard.nextLine();
    }

    private static String getPackLeaderName() {
        keyboard.nextLine(); 
        System.out.println("Enter the Wolf's Pack Leader Name: ");
        return keyboard.nextLine();
    }
}
