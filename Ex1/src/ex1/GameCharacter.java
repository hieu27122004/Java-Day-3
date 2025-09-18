package ex1;

import java.util.*;

public abstract class GameCharacter {
    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;
    protected int mana;
    protected int maxMana;
    protected Map<StatType, Integer> baseStats;
    protected List<Ability> abilities;
    protected Equipment equipment;
    protected List<StatusEffect> activeEffects;
    protected int statPointsToAllocate;

    public GameCharacter(String name) {
        this.name = name;
        this.level = 1;
        this.baseStats = new EnumMap<>(StatType.class);
        for (StatType st : StatType.values()) baseStats.put(st, 0);
        this.maxHealth = 100;
        this.health = maxHealth;
        this.maxMana = 50;
        this.mana = maxMana;
        this.abilities = new ArrayList<>();
        this.equipment = new Equipment();
        this.activeEffects = new ArrayList<>();
        this.statPointsToAllocate = 0;
    }

    public abstract void performBasicAttack(GameCharacter target);
    public abstract void useAbility(Ability ability, GameCharacter target);
    public abstract double calculateDamageReduction();
    public abstract void levelUp();
    public abstract void allocateStatPoint(StatType stat);

    public void takeDamage(int dmg) {
        double reduction = calculateDamageReduction();
        int reduced = (int) (dmg * (1 - reduction));
        health -= reduced;
        if (health < 0) health = 0;
        System.out.println(name + " takes " + reduced + " damage (after reduction), health now " + health);
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
        System.out.println(name + " heals " + amount + ", health now " + health);
    }

    public void spendMana(int amount) {
        if (mana < amount) throw new IllegalStateException(name + " does not have enough mana!");
        mana -= amount;
    }

    public void restoreMana(int amount) {
        mana += amount;
        if (mana > maxMana) mana = maxMana;
    }

    public void endTurn() {
        for (Ability ab : abilities) ab.decrementCooldown();
        Iterator<StatusEffect> it = activeEffects.iterator();
        while (it.hasNext()) {
            StatusEffect se = it.next();
            se.applyEffect(this);
            se.decrementDuration();
            if (se.isExpired()) {
                System.out.println("Status effect " + se.getName() + " on " + name + " expired.");
                it.remove();
            }
        }
    }

    public Map<StatType, Integer> getTotalStats() {
        Map<StatType, Integer> total = new EnumMap<>(StatType.class);
        for (StatType st : StatType.values()) total.put(st, baseStats.get(st));
        Map<StatType, Integer> bonuses = equipment.calculateStatBonuses();
        for (Map.Entry<StatType, Integer> e : bonuses.entrySet()) {
            total.merge(e.getKey(), e.getValue(), Integer::sum);
        }
        for (StatusEffect se : activeEffects) {
            for (Map.Entry<StatType, Integer> e : se.getStatModifiers().entrySet()) {
                total.merge(e.getKey(), e.getValue(), Integer::sum);
            }
        }
        return total;
    }

    public boolean isAlive() { return health > 0; }

    @Override
    public String toString() {
        return String.format("%s (Level %d) HP: %d/%d Mana: %d/%d", name, level, health, maxHealth, mana, maxMana);
    }
}
