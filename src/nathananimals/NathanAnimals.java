package nathananimals;

import java.util.Scanner;

public class NathanAnimals {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== Animal Menu ====");
            System.out.println("1. Dog");
            System.out.println("2. Bird");
            System.out.println("3. Fish");
            System.out.println("4. Frog");
            System.out.println("5. Exit");
            System.out.print("Choose an animal [1-5]: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter your animal's name: ");
                String name = input.nextLine();

                System.out.print("Enter your animal's species: ");
                String species = input.nextLine();

                System.out.print("Where does your animal live? ");
                String live = input.nextLine();

                AnimalsTools animal = switch (choice) {
                    case 1 -> new Dog(name, species, live);
                    case 2 -> new Bird(name, species, live);
                    case 3 -> new Fish(name, species, live);
                    case 4 -> new Frog(name, species, live);
                    default -> null;
                };

                if (animal != null) {
                    animal.introduce();
                }
            } else if (choice != 5) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        System.out.println("Goodbye!");
    }
}
