public class Warrior extends Character implements InnerAttackable {
    public Warrior(String name) {
        super(name, "Warrior", 150, 90, 40, 60);
    }

    @Override
    public void attack() {
        System.out.println("Warrior attacks with a mighty sword!");
    }
    
    @Override
    public void displayRole() {
        System.out.println("Role: Warrior - Master of physical combat");
    }
}