import java.*;
public class main {

    public static void main(String[] args) {
        Scanner in =new Scanner(System.in());
        String player_name;
        System.out.println("-------------------");
        System.out.println("Java Quest-Project");
        System.out.println("-------------------");
        System.out.print("Enter the name: ");
        player_name=in.nextLine();
        System.out.println("Choose your character: 
                              \n  1. Warrior
                              \n  2. Mage
                              \n  3. Assassin");
        System.out.print("Enter the choice: ");
        int choice_charater=0;
        switch (choice_charater) {
            case choice_charater=1:
                /*
                Class: Warrior
                Health: 150
                Strength: 90
                Intelligence: 40
                Agility: 60 */
                int character_health=150, character_strength=90, character_intelligence=40, character_agility=60;
                String character_class="Warrior";
                System.out.println("Class: "+character_class+ "\n"
                                    "Health: "+character_health+ "\n"
                                    "Strength: "+character_strength+ "\n"
                                    "Intelligence: "+character_intelligence+ "\n"
                                    "Agility: "+character_agility+ "\n");
                break;

            case choice_charater=2:
                /*
                class = "Mage";
                health = 90;
                strength = 40;
                intelligence = 100;
                agility = 70; */
                int character_health=90, character_strength=40, character_intelligence=100, character_agility=70;
                String character_class="Mage";
                System.out.println("Class: "+character_class+ "\n"
                                    "Health: "+character_health+ "\n"
                                    "Strength: "+character_strength+ "\n"
                                    "Intelligence: "+character_intelligence+ "\n"
                                    "Agility: "+character_agility+ "\n");
                break;
            
            case choice_charater=2:
                /*
                class = "Assassin";
                health = 110;
                strength = 70;
                intelligence = 60;
                agility = 100;
                 */
                int character_health=100, character_strength=70, character_intelligence=60, character_agility=100;
                String character_class="Assassin";
                System.out.println("Class: "+character_class+ "\n"
                                    "Health: "+character_health+ "\n"
                                    "Strength: "+character_strength+ "\n"
                                    "Intelligence: "+character_intelligence+ "\n"
                                    "Agility: "+character_agility+ "\n");
                break;
            
            default:
                break;
        }

    }
}