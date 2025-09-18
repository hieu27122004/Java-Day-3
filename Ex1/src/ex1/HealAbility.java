package ex1;

public class HealAbility extends Ability {
    private int healAmount;

    public HealAbility() {
        super("Heal", 8, 2);
        this.healAmount = 25;
    }

    @Override
    public void execute(GameCharacter user, GameCharacter target) {
        System.out.println(user.name + " casts Heal on " + target.name + " restoring " + healAmount + " health.");
        target.heal(healAmount);
    }
}
