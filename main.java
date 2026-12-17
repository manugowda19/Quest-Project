import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("-------------------");
            System.out.println("Java Quest-Project");
            System.out.println("-------------------");
            System.out.print("Enter the name: ");
            String playerName = in.nextLine();
            System.out.println("Welcome, " + playerName + "!");
            System.out.println("Choose your character:\n"
                    + "1. Warrior\n"
                    + "2. Mage\n"
                    + "3. Assassin");
            System.out.print("Enter the choice: ");

            if (!in.hasNextInt()) {
                System.out.println("Invalid Choice");
                return;
            }

            int choice = in.nextInt();
            String characterClass;
            int characterHealth;
            int characterStrength;
            int characterIntelligence;
            int characterAgility;

            switch (choice) {
                case 1:
                    characterClass = "Warrior";
                    characterHealth = 150;
                    characterStrength = 90;
                    characterIntelligence = 40;
                    characterAgility = 60;
                    break;
                case 2:
                    characterClass = "Mage";
                    characterHealth = 90;
                    characterStrength = 40;
                    characterIntelligence = 100;
                    characterAgility = 70;
                    break;
                case 3:
                    characterClass = "Assassin";
                    characterHealth = 110;
                    characterStrength = 70;
                    characterIntelligence = 60;
                    characterAgility = 100;
                    break;
                default:
                    System.out.println("Invalid Choice");
                    return;
            }

            System.out.println("Class: " + characterClass + "\n"
                    + "Health: " + characterHealth + "\n"
                    + "Strength: " + characterStrength + "\n"
                    + "Intelligence: " + characterIntelligence + "\n"
                    + "Agility: " + characterAgility);
        }
    }
}