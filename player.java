public abstract class player {
    //player name
    private String nameString;
    private String characterClass;
    
    private int characterHealth;
    private int characterStrength;
    private int characterIntelligence;
    private int characterAgility;

    //assising the values in the variable constrain
    public player(String nameString, String characterClass, int characterHealth, int characterStrength, int characterIntelligence, int characterAgility){
        this.nameString=nameString;
        this.characterClass=characterClass;
        this.characterHealth=characterHealth;
        this.characterAgility=characterAgility;
        this.characterIntelligence=characterIntelligence;
        this.characterStrength=characterStrength;
    }

    public abstract void displayRole();
    
    public void displayProfile(){
        System.out.println("\n ========Character Profile ===========\n Name: "+nameString);
        System.out.println("\n Class: " + characterClass + "\n"
                    + "Health: " + characterHealth + "\n"
                    + "Strength: " + characterStrength + "\n"
                    + "Intelligence: " + characterIntelligence + "\n"
                    + "Agility: " + characterAgility);
    }
}