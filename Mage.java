public class Mage extends Character implements InnerAttackable {
    public Mage(String name) {
        super(name, "Mage", 90, 40, 100, 70);
    }

    @Override
    public void attack() {
        System.out.println("Mage casts a powerful spell!");
    }
    
    @Override
    public void displayRole() {
        System.out.println("Role: Mage - Master of magical arts");
    }
}