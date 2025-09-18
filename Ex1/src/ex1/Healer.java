package ex1;

public class Healer extends GameCharacter {

    public Healer(String name) {
        super(name);
        baseStats.put(StatType.WISDOM, 10);
        baseStats.put(StatType.INTELLIGENCE, 7);
        baseStats.put(StatType.VITALITY, 5);
        baseStats.put(StatType.AGILITY, 3);
        baseStats.put(StatType.STRENGTH, 2);
        baseStats.put(StatType.LUCK, 1);
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = getTotalStats().get(StatType.INTELLIGENCE);
        System.out.println(name + " uses staff to lightly attack " + target.name + " for " + dmg + " damage.");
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
        double reduction = vit * 0.007;
        if (reduction > 0.35) reduction = 0.35;
        return reduction;
    }

    @Override
    public void levelUp() {
        level++;
        statPointsToAllocate += 3;
        maxHealth += 12;
        health = maxHealth;
        maxMana += 15;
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
