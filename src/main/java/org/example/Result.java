package org.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class Result {
    private final Map<Item, Integer> selectedItems;
    private int totalValue;
    private int totalWeight;

    public Result() {
        this.selectedItems = new LinkedHashMap<>();
        this.totalValue = 0;
        this.totalWeight = 0;
    }

    public void addItem(Item item) {
        selectedItems.put(item, selectedItems.getOrDefault(item, 0) + 1);
        totalValue += item.getValue();
        totalWeight += item.getWeight();
    }

    public Map<Item, Integer> getSelectedItems() {
        return selectedItems;
    }

    public int getTotalValue() {
        return totalValue;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public boolean isEmpty() {
        return selectedItems.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Item, Integer> entry : selectedItems.entrySet()) {
            Item item = entry.getKey();
            int count = entry.getValue();

            sb.append("No: ")
                    .append(item.getId())
                    .append(" v: ")
                    .append(item.getValue())
                    .append(" w: ")
                    .append(item.getWeight())
                    .append(" count: ")
                    .append(count)
                    .append("\n");
        }

        sb.append("Weight: ").append(totalWeight).append("\n");
        sb.append("Value: ").append(totalValue).append("\n");

        return sb.toString();
    }
}