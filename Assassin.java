public class Assassin extends Character implements InnerAttackable {
    public Assassin(String name) {
        super(name, "Assassin", 110, 70, 60, 100);
    }

    @Override
    public void attack() {
        System.out.println("Assassin strikes from the shadows!");
    }
    
    @Override
    public void displayRole() {
        System.out.println("Role: Assassin - Master of stealth and precision");
    }
}