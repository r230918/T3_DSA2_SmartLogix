package dsa;

import models.Product;
import java.util.ArrayList;

public class Knapsack {

    public ArrayList<Product> selectProducts(ArrayList<Product> products, int capacity) {

        int n = products.size();

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            Product p = products.get(i - 1);

            int weight = (int) p.getWeight();
            int value = (int) p.getPrice();

            for (int w = 0; w <= capacity; w++) {

                if (weight <= w) {

                    dp[i][w] = Math.max(
                            value + dp[i - 1][w - weight],
                            dp[i - 1][w]);

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        ArrayList<Product> selected = new ArrayList<>();

        int w = capacity;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                Product p = products.get(i - 1);

                selected.add(p);

                w -= (int) p.getWeight();
            }
        }

        return selected;
    }
}