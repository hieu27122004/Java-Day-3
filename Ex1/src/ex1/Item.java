package ex1;

import java.util.HashMap;
import java.util.Map;

public class Item {
    private String name;
    private Map<StatType, Integer> statBonuses;

    public Item(String name) {
        this.name = name;
        this.statBonuses = new HashMap<>();
    }

    public String getName() { return name; }
    public void addStatBonus(StatType stat, int value) { statBonuses.put(stat, value); }
    public Map<StatType, Integer> getStatBonuses() { return statBonuses; }
}
