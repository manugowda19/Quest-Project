import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner in = new Scanner(System.in)) {

            System.out.println("==================");
            System.out.println("    JAVA QUEST");
            System.out.println("==================");

            System.out.print("Enter your name: ");
            String name = in.nextLine();

            System.out.println("\nChoose your character:");
            System.out.println("1. Warrior");
            System.out.println("2. Mage");
            System.out.println("3. Assassin");

            System.out.print("Enter your choice: ");

            if (!in.hasNextInt()) {
                System.out.println("Invalid choice!");
                return;
            }

            int choice = in.nextInt();

            // Runtime polymorphism
            Character player;

            switch (choice) {

                case 1:
                    player = new Warrior(name);
                    break;

                case 2:
                    player = new Mage(name);
                    break;

                case 3:
                    player = new Assassin(name);
                    break;

                default:
                    System.out.println("Invalid choice!");
                    return;
            }

            System.out.println("\nCharacter created successfully!");

            player.displayRole();
            player.displayStats();
            player.displayProfile();

            System.out.println("\n===== ATTACK TEST =====");

            player.attack();

            System.out.println("\nYour adventure begins!");
        }
    }
}