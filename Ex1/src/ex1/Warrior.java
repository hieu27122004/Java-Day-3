package ex1;

public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name);
        baseStats.put(StatType.STRENGTH, 10);
        baseStats.put(StatType.VITALITY, 8);
        baseStats.put(StatType.AGILITY, 5);
        baseStats.put(StatType.INTELLIGENCE, 2);
        baseStats.put(StatType.WISDOM, 2);
        baseStats.put(StatType.LUCK, 1);
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = getTotalStats().get(StatType.STRENGTH);
        System.out.println(name + " swings sword at " + target.name + " for " + dmg + " damage.");
        target.takeDamage(dmg);
    }

    @Override
    public void useAbility(Ability ability, GameCharacter target) {
        if (!abilities.contains(ability)) {
            System.out.println(name + " doesn't have ability " + ability.getName());
            return;
        }
        if (!ability.isReady()) {
            System.out.println(ability.getName() + " is on cooldown for " + ability.getRemainingCooldown() + " more turns.");
            return;
        }
        if (mana < ability.getManaCost()) {
            System.out.println(name + " doesn't have enough mana to use " + ability.getName());
            return;
        }
        spendMana(ability.getManaCost());
        ability.execute(this, target);
        ability.resetCooldown();
    }

    @Override
    public double calculateDamageReduction() {
        int vit = getTotalStats().get(StatType.VITALITY);
        double reduction = vit * 0.01;
        if (reduction > 0.5) reduction = 0.5;
        return reduction;
    }

    @Override
    public void levelUp() {
        level++;
        statPointsToAllocate += 3;
        maxHealth += 20;
        health = maxHealth;
        maxMana += 5;
        mana = maxMana;
        System.out.println(name + " leveled up to " + level + "! +Health, +Mana, +stat points");
    }

    @Override
    public void allocateStatPoint(StatType stat) {
        if (statPointsToAllocate <= 0) {
            System.out.println(name + " has no stat points to allocate.");
            return;
        }
        baseStats.merge(stat, 1, Integer::sum);
        statPointsToAllocate--;
        System.out.println(name + " increased " + stat + " to " + baseStats.get(stat));
    }
}
