package ex1;

public abstract class Ability {
    private String name;
    private int manaCost;
    private int cooldown;
    private int remainingCooldown;

    public Ability(String name, int manaCost, int cooldown) {
        this.name = name;
        this.manaCost = manaCost;
        this.cooldown = cooldown;
        this.remainingCooldown = 0;
    }

    public String getName() { return name; }
    public int getManaCost() { return manaCost; }
    public int getCooldown() { return cooldown; }
    public int getRemainingCooldown() { return remainingCooldown; }
    public boolean isReady() { return remainingCooldown <= 0; }
    public void resetCooldown() { this.remainingCooldown = cooldown; }
    public void decrementCooldown() { if (remainingCooldown > 0) remainingCooldown--; }
    public abstract void execute(GameCharacter user, GameCharacter target);
}
