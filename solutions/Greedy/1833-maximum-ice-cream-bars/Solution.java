import java.util.*;

class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int mx = 0;

        // Find maximum cost
        for (int cost : costs) {
            mx = Math.max(mx, cost);
        }

        // Frequency array
        int[] freq = new int[mx + 1];

        // Count frequency of each cost
        for (int cost : costs) {
            freq[cost]++;
        }

        int count = 0;

        // Buy ice creams starting from the cheapest
        for (int cost = 1; cost <= mx; cost++) {
            if (coins < cost) {
                break;
            }

            if (freq[cost] == 0) {
                continue;
            }

            int canBuy = Math.min(freq[cost], coins / cost);

            count += canBuy;
            coins -= canBuy * cost;
        }

        return count;
    }
}