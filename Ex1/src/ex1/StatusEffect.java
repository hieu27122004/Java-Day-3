package ex1;

import java.util.HashMap;
import java.util.Map;

public abstract class StatusEffect {
    private String name;
    private StatusEffectType type;
    private int duration;
    private Map<StatType, Integer> statModifiers;
    private double damageOverTime;
    private double healOverTime;

    public StatusEffect(String name, StatusEffectType type, int duration) {
        this.name = name;
        this.type = type;
        this.duration = duration;
        this.statModifiers = new HashMap<>();
        this.damageOverTime = 0;
        this.healOverTime = 0;
    }

    public String getName() { return name; }
    public StatusEffectType getType() { return type; }
    public int getDuration() { return duration; }
    public void decrementDuration() { this.duration = Math.max(0, this.duration - 1); }
    public Map<StatType, Integer> getStatModifiers() { return statModifiers; }
    public void addStatModifier(StatType stat, int value) { statModifiers.put(stat, value); }
    public double getDamageOverTime() { return damageOverTime; }
    public void setDamageOverTime(double dot) { this.damageOverTime = dot; }
    public double getHealOverTime() { return healOverTime; }
    public void setHealOverTime(double hot) { this.healOverTime = hot; }
    public boolean isExpired() { return duration <= 0; }

    public void applyEffect(GameCharacter target) {
        if (damageOverTime > 0) target.takeDamage((int) damageOverTime);
        if (healOverTime > 0) target.heal((int) healOverTime);
    }
}
