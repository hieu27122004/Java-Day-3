package ex1;

public class Archer extends GameCharacter {

    public Archer(String name) {
        super(name);
        baseStats.put(StatType.AGILITY, 10);
        baseStats.put(StatType.STRENGTH, 5);
        baseStats.put(StatType.VITALITY, 5);
        baseStats.put(StatType.INTELLIGENCE, 3);
        baseStats.put(StatType.WISDOM, 2);
        baseStats.put(StatType.LUCK, 2);
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = getTotalStats().get(StatType.AGILITY);
        System.out.println(name + " shoots an arrow at " + target.name + " for " + dmg + " damage.");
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
        int agi = getTotalStats().get(StatType.AGILITY);
        double reduction = agi * 0.008; // mỗi agility ~0.8% giảm
        if (reduction > 0.4) reduction = 0.4;
        return reduction;
    }

    @Override
    public void levelUp() {
        level++;
        statPointsToAllocate += 3;
        maxHealth += 15;
        health = maxHealth;
        maxMana += 10;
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
