// An abstract base class for characters in the game.
public abstract class Character implements InnerAttackable {
    protected String name;
    protected String characterClass;
    protected int characterHealth;
    protected int characterStrength;
    protected int characterIntelligence;
    protected int characterAgility;

    public Character(String name, String characterClass, int characterHealth, int characterStrength, int characterIntelligence, int characterAgility) {
        this.name = name;
        this.characterClass = characterClass;
        this.characterHealth = characterHealth;
        this.characterStrength = characterStrength;
        this.characterIntelligence = characterIntelligence;
        this.characterAgility = characterAgility;
    }

    public String getName() {
        return name;
    }

    public String getCharacterClass() {
        return characterClass;
    }

    public int getCharacterHealth() {
        return characterHealth;
    }

    public int getCharacterStrength() {
        return characterStrength;
    }

    public int getCharacterIntelligence() {
        return characterIntelligence;
    }

    public int getCharacterAgility() {
        return characterAgility;
    }
    
    public abstract void displayRole();

    public void displayStats() {
        System.out.println("Stats:");
        System.out.println("Health: " + characterHealth);
        System.out.println("Strength: " + characterStrength);
        System.out.println("Intelligence: " + characterIntelligence);
        System.out.println("Agility: " + characterAgility);
    }

    public void displayProfile() {
        System.out.println("\n ========Character Profile ===========\n Class: " + characterClass + "\n"
                    + "Health: " + characterHealth + "\n"
                    + "Strength: " + characterStrength + "\n"
                    + "Intelligence: " + characterIntelligence + "\n"
                    + "Agility: " + characterAgility);
    }
}
