package ex1;

public class Fireball extends Ability {
    private int damage;

    public Fireball() {
        super("Fireball", 10, 3);
        this.damage = 30;
    }

    @Override
    public void execute(GameCharacter user, GameCharacter target) {
        System.out.println(user.name + " casts Fireball on " + target.name + " for " + damage + " damage.");
        target.takeDamage(damage);
    }
}
