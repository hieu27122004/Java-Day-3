package ex1;

import java.util.*;

public class Equipment {
    private Map<EquipmentSlot, Item> equippedItems;

    public Equipment() {
        this.equippedItems = new HashMap<>();
    }

    public void equipItem(EquipmentSlot slot, Item item) { equippedItems.put(slot, item); }
    public void unequipItem(EquipmentSlot slot) { equippedItems.remove(slot); }
    public Item getItemAtSlot(EquipmentSlot slot) { return equippedItems.get(slot); }
    public List<Item> getAllItems() { return new ArrayList<>(equippedItems.values()); }

    public Map<StatType, Integer> calculateStatBonuses() {
        Map<StatType, Integer> bonuses = new HashMap<>();
        for (Item item : equippedItems.values()) {
            for (Map.Entry<StatType, Integer> e : item.getStatBonuses().entrySet()) {
                bonuses.merge(e.getKey(), e.getValue(), Integer::sum);
            }
        }
        return bonuses;
    }
}
