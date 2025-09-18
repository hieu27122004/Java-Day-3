package ex1;

public class Main {
    public static void main(String[] args) {
        Warrior w = new Warrior("Hieu");
        Mage m = new Mage("Trung");
        Archer a = new Archer("Tran");
        Healer h = new Healer("SP");

        m.abilities.add(new Fireball());
        h.abilities.add(new HealAbility());

        Team heroes = new Team("Heroes");
        heroes.addMember(w);
        heroes.addMember(m);
        heroes.addMember(a);
        heroes.addMember(h);

        Warrior enemy1 = new Warrior("Orc");
        enemy1.levelUp();
        Mage enemy2 = new Mage("Dark ");
        Archer enemy3 = new Archer("Light");

        Team enemies = new Team("Enemies");
        enemies.addMember(enemy1);
        enemies.addMember(enemy2);
        enemies.addMember(enemy3);

        Battle battle = new Battle(heroes, enemies);
        battle.start();
    }
}
