import java.util.Arrays;
import java.util.Scanner;

class Item {
    String name;
    int weight;
    int value;

    Item(String name, int weight, int value) {
        this.name = name;
        this.weight = weight;
        this.value = value;
    }

    double getRatio() {
        return (double) value / weight;
    }
}

public class Main {

    // Bubble Sort: highest value-to-weight ratio first
    static void sortItems(Item[] items) {
        for (int i = 0; i < items.length - 1; i++) {
            for (int j = 0; j < items.length - i - 1; j++) {
                if (items[j].getRatio() < items[j + 1].getRatio()) {
                    Item temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
    }

    // Greedy Algorithm
    static void greedyPacking(Item[] original, int capacity) {
        Item[] items = original.clone();
        sortItems(items);

        int totalWeight = 0;
        int totalValue = 0;
        StringBuilder selected = new StringBuilder();

        for (Item item : items) {
            if (totalWeight + item.weight <= capacity) {
                if (selected.length() > 0) {
                    selected.append(", ");
                }
                selected.append(item.name);
                totalWeight += item.weight;
                totalValue += item.value;
            }
        }

        if (selected.length() == 0) {
            selected.append("None");
        }

        System.out.println("\\n--- GREEDY ALGORITHM ---");
        System.out.println("Selected Items: " + selected);
        System.out.println("Total Weight: " + totalWeight);
        System.out.println("Total Value: " + totalValue);
    }

    // 0/1 Knapsack using Dynamic Programming
    static void knapsackPacking(Item[] items, int capacity) {
        int n = items.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (items[i - 1].weight <= w) {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        items[i - 1].value
                            + dp[i - 1][w - items[i - 1].weight]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Backtracking to find selected items
        boolean[] chosen = new boolean[n];
        int remainingCapacity = capacity;

        for (int i = n; i > 0; i--) {
            if (dp[i][remainingCapacity] != dp[i - 1][remainingCapacity]) {
                chosen[i - 1] = true;
                remainingCapacity -= items[i - 1].weight;
            }
        }

        StringBuilder selected = new StringBuilder();
        int totalWeight = 0;
        int totalValue = 0;

        for (int i = 0; i < n; i++) {
            if (chosen[i]) {
                if (selected.length() > 0) {
                    selected.append(", ");
                }
                selected.append(items[i].name);
                totalWeight += items[i].weight;
                totalValue += items[i].value;
            }
        }

        if (selected.length() == 0) {
            selected.append("None");
        }

        System.out.println("\\n--- DYNAMIC PROGRAMMING (0/1 KNAPSACK) ---");
        System.out.println("Selected Items: " + selected);
        System.out.println("Total Weight: " + totalWeight);
        System.out.println("Total Value: " + totalValue);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   WAREHOUSE PACKING OPTIMIZER");
        System.out.println("================================");

        System.out.print("Enter Container Capacity: ");
        int capacity = sc.nextInt();

        if (capacity < 0) {
            System.out.println("Invalid capacity. It cannot be negative.");
            sc.close();
            return;
        }

        System.out.print("Enter Number of Items: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid number of items.");
            sc.close();
            return;
        }

        Item[] inputItems = new Item[n];
        int validCount = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\\nEnter Details of Item " + (i + 1));

            System.out.print("Item Name: ");
            String name = sc.next();

            System.out.print("Item Weight: ");
            int weight = sc.nextInt();

            System.out.print("Item Value: ");
            int value = sc.nextInt();

            if (weight <= 0) {
                System.out.println("Invalid weight. It must be greater than 0. Item rejected.");
            } else if (value <= 0) {
                System.out.println("Invalid value. It must be greater than 0. Item rejected.");
            } else {
                inputItems[validCount++] = new Item(name, weight, value);
                System.out.println("Item added successfully!");
            }
        }

        Item[] items = Arrays.copyOf(inputItems, validCount);

        System.out.println("\\n================================");
        System.out.println("           FINAL RESULTS");
        System.out.println("================================");

        greedyPacking(items, capacity);
        knapsackPacking(items, capacity);

        System.out.println("\\n================================");
        System.out.println("        PROGRAM COMPLETED");
        System.out.println("================================");

        sc.close();
    }
}
